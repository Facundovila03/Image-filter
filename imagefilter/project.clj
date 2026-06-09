(defproject imagefilter "0.1.0-SNAPSHOT"
            :description "FIXME: write description"
            :url "https://example.com/FIXME"
            :license {:name "EPL-2.0 OR GPL-2.0-or-later WITH Classpath-exception-2.0"
                      :url "https://www.eclipse.org/legal/epl-2.0/"}

            :dependencies [[org.clojure/clojure "1.12.2"]
                           [org.openjfx/javafx-base "21"]
                           [org.openjfx/javafx-graphics "21"]
                           [org.openjfx/javafx-controls "21"]
                           [org.openjfx/javafx-fxml "21"]
                           [org.openjfx/javafx-swing "21"]]

            :main ^:skip-aot imagefilter.core
            :java-source-paths ["src"]
            :target-path "target/%s"
            :profiles {:uberjar {:aot :all
                                 :jvm-opts ["-Dclojure.compiler.direct-linking=true"]}})