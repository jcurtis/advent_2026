(ns day01)

(defn solve1 [input]
  (apply *
         (map first
              (take-last 3
                         (sort-by second
                                  (frequencies
                                   (map Integer/parseInt (clojure.string/split-lines input))))))))

(defn run [input]
  println (solve1 (slurp input)))
