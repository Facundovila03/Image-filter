(ns imagefilter.filtros)

(def MAX-VALUE 255)
(def MIN-VALUE 0)


(defn desempaquetar [pixel]
  [(bit-and (bit-shift-right pixel 16) 0xFF)   ; r
   (bit-and (bit-shift-right pixel 8)  0xFF)   ; g
   (bit-and pixel 0xFF)])                      ; b

(defn empaquetar [[r g b]]
  (bit-or (bit-shift-left r 16)
          (bit-shift-left g 8)
          b))

(defn desaturar_pixel [[r g b]]
  (let [gris (int (/ (+ r g b)3))]
    [gris gris gris]))


(defn desaturar [pixels]
  (mapv (comp empaquetar desaturar_pixel desempaquetar) pixels ))

(defn invertir [pixels]
  (mapv (comp empaquetar
              (fn [[r g b]]
                [(- MAX-VALUE r)
                 (- MAX-VALUE g)
                 (- MAX-VALUE b)])
              desempaquetar)
        pixels))


(defn range-check[v]
  (min MAX-VALUE (max MIN-VALUE v)))

(defn brillo
  [num pixels]
  (mapv  (comp empaquetar
               (fn [[r g b]]
                 [(range-check(+ r num))
                  (range-check(+ g num))
                  (range-check(+ b num))])
               desempaquetar)
        pixels))