(ns imagefilter.core
    (:import [javafx.application Application])
    (:gen-class))

(defn -main
  [& args]
  (Application/launch (Class/forName "imagefilter.ui.App")
                      (into-array String args)))
