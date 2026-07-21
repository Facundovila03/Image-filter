(ns imagefilter.pipeline
  (:require [imagefilter.filtros :as filtros]))


(def AVAILABLE-FILTERS
  {:desaturar  {:fn filtros/desaturar}
   :invertir   {:fn filtros/invertir}
   :brillo     {:fn filtros/brillo}
   :difuminado {:fn filtros/difuminado}
   :realce     {:fn filtros/realce}
   :bordes     {:fn filtros/deteccion-bordes}})



(defn apply-pipeline
  [pipeline pixels width height]
  (reduce
    (fn [px {:keys [id value]}]
      (let [filter-fn (:fn (get AVAILABLE-FILTERS id))]
        (filter-fn value width height px)))
    pixels
    pipeline))