(ns imagefilter.pipeline
  (:require [imagefilter.filtros :as filtros]))


(def AVAILABLE-FILTERS
  {:desaturar  {:label "Desaturar"  :fn filtros/desaturar}
   :invertir   {:label "Invertir"   :fn filtros/invertir}
   :brillo     {:label "Brillo"     :fn filtros/brillo           :needs-value true}
   :difuminado {:label "Difuminado" :fn filtros/difuminado       :needs-dimensions true}
   :realce     {:label "Realce"     :fn filtros/realce           :needs-dimensions true}
   :bordes     {:label "Bordes"     :fn filtros/deteccion-bordes :needs-dimensions true}})


(defn make-pipeline [] [])

(defn add-filter
  [pipeline filter-id]
  (if-let [entry (get AVAILABLE-FILTERS filter-id)]
    (conj pipeline {:id filter-id :label (:label entry)})
    pipeline))

(defn remove-filter
  [pipeline idx]
  (vec (concat (subvec pipeline 0 idx)
               (subvec pipeline (inc idx)))))

(defn clear-pipeline [_pipeline] [])

(defn apply-pipeline
  [pipeline pixels width height]
  (reduce
    (fn [px {:keys [id value]}]
      (let [filter-entry (get AVAILABLE-FILTERS id)
            filter-fn    (:fn filter-entry)]
        (cond
          (:needs-dimensions filter-entry) (filter-fn width height px)
          (:needs-value filter-entry)      (filter-fn value px)
          :else                            (filter-fn px))))
    pixels
    pipeline))