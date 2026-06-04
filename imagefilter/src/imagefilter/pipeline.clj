(ns imagefilter.pipeline)
;; require va a necesitar los filtros despues
;; [{:id :desaturar  :label "Desaturar"  :fn fn-ref}  ...]

(def AVAILABLE-FILTERS
  {:desaturar {:label "Desaturar"  :fn filtros/desaturar}
   :invertir  {:label "Invertir"   :fn filtros/invertir}
   :brillo+   {:label "Brillo +"   :fn (partial filtros/brillo  50)}
   :brillo-   {:label "Brillo -"   :fn (partial filtros/brillo -50)}
   :difuminado {:label "Difuminado" :fn :needs-dimensions}
   :realce     {:label "Realce"     :fn :needs-dimensions}})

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

(defn clear-pipeline
  [_pipeline]
  [])

(defn apply-pipeline
  [pipeline pixels width height]
  (reduce (fn [px {:keys [id]}]
            (let [filter-entry (get AVAILABLE-FILTERS id)
                  filter-fn    (:fn filter-entry)]
              (if (= filter-fn :needs-dimensions)
                (case id
                  :difuminado (filtros/difuminado  width height px)
                  :realce     (filtros/realce      width height px)
                  px)
                (filter-fn px))))
          pixels
          pipeline))