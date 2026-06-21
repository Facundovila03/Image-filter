(ns imagefilter.filtros)

(def VALOR-MAX 255)
(def VALOR-MIN 0)

(def KERNEL-DIFUMINADO
  {:kernel [[1 1 1]
            [1 1 1]
            [1 1 1]]
   :divisor 9})

(def KERNEL-REALCE
  {:kernel [[ 0 -1  0]
            [-1  5 -1]
            [ 0 -1  0]]
   :divisor 1})

(def KERNEL-BORDES
  {:kernel [[-1 -1 -1]
            [-1  8 -1]
            [-1 -1 -1]]
   :divisor 1})


;; MANEJO DE PIXELS
(defn desempaquetar [pixel]
  [(bit-and (bit-shift-right pixel 16) 0xFF)   ; r
   (bit-and (bit-shift-right pixel 8)  0xFF)   ; g
   (bit-and pixel 0xFF)])                      ; b

(defn empaquetar [[r g b]]
  (bit-or (bit-shift-left 0xFF 24)
          (bit-shift-left r 16)
          (bit-shift-left g 8)
          b))


;; FUNCIONES AUXILIARES
(defn desaturar_pixel [[r g b]]
  (let [gris (int (/ (+ r g b) 3))]
    [gris gris gris]))

(defn check-rango [v]
  (min VALOR-MAX (max VALOR-MIN v)))

(defn asegurar-rango
  [img fil col ancho alto]
  (get-in img
          [(max 0 (min (- alto 1) fil))
           (max 0 (min (- ancho 1) col))]))

(defn convolucionar-pixel
  [img kernel divisor fil col ancho alto]
  (let [k-size (count kernel)
        centro (quot k-size 2)
        [r g b]
        (reduce
          (fn [[r g b] [kr kc]]
            (let [pixel   (asegurar-rango img (+ fil (- kr centro)) (+ col (- kc centro)) ancho alto)
                  peso    (get-in kernel [kr kc])
                  [pr pg pb] pixel]

              [(+ r (* peso pr))
               (+ g (* peso pg))
               (+ b (* peso pb))]))

          [0 0 0]

          (for [kr (range k-size)
                kc (range k-size)]
            [kr kc]))]

    [(check-rango (int (/ r divisor)))
     (check-rango (int (/ g divisor)))
     (check-rango (int (/ b divisor)))]))

(defn convolucionar
  [{:keys [kernel divisor]} ancho alto pixels]
  (let [img (mapv vec (partition ancho (mapv desempaquetar pixels)))]
    (vec
      (apply concat
             (pmap
               (fn [fil]
                 (map (fn [col]
                        (empaquetar (convolucionar-pixel img kernel divisor fil col ancho alto)))
                      (range ancho)))
               (range alto))))))


;; FILTROS POR PIXEL
(defn desaturar [_value _ancho _alto pixels]
  (vec (pmap (comp empaquetar desaturar_pixel desempaquetar) pixels)))

(defn invertir [_value _ancho _alto pixels]
  (vec (pmap (comp empaquetar
                   (fn [[r g b]]
                     [(- VALOR-MAX r)
                      (- VALOR-MAX g)
                      (- VALOR-MAX b)])
                   desempaquetar)
             pixels)))

(defn brillo
  [num _ancho _alto pixels]
  (vec (pmap (comp empaquetar
                   (fn [[r g b]]
                     [(check-rango (+ r num))
                      (check-rango (+ g num))
                      (check-rango (+ b num))])
                   desempaquetar)
             pixels)))


;; FILTROS POR VECINDAD
(defn difuminado
  [_value ancho alto pixels]
  (convolucionar KERNEL-DIFUMINADO ancho alto pixels))

(defn realce
  [_value ancho alto pixels]
  (convolucionar KERNEL-REALCE ancho alto pixels))

(defn deteccion-bordes
  [_value ancho alto pixels]
  (convolucionar KERNEL-BORDES ancho alto pixels))