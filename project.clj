(defproject advent_2026 "0.1.0-SNAPSHOT"
  :description "Advent of Code 2026"
  :dependencies [[org.clojure/clojure "1.12.2"]]
  :main ^:skip-aot advent-2026.core
  :target-path "target/%s"
  :profiles {:uberjar {:aot :all
                       :jvm-opts ["-Dclojure.compiler.direct-linking=true"]}}
  :plugins [[dev.weavejester/lein-cljfmt "0.16.6"]
            [cider/cider-nrepl "0.62.2"]])
