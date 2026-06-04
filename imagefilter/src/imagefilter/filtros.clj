(ns imagefilter.filtros)

(defn desaturar_pixel [pixel]
  (let [r    (bit-and (bit-shift-right pixel 16) 0xFF)
        g    (bit-and (bit-shift-right pixel 8)  0xFF)
        b    (bit-and pixel 0xFF)
        a    (bit-and (bit-shift-right pixel 24) 0xFF)
        gris (int (/ (+ r g b) 3))]
    (bit-or (bit-shift-left a 24)
            (bit-shift-left gris 16)
            (bit-shift-left gris 8)
            gris)))

(defn desaturar [pixels]
  (mapv desaturar_pixel pixels))