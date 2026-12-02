(ns day01)

(defn solve [taker input]
  (apply *
         (map first
              (taker 3
                         (sort-by second
                                  (frequencies
                                   (map Integer/parseInt (clojure.string/split-lines input))))))))

(defn solve1 [input] (solve take-last (slurp input)))

(defn solve2 [input] (solve take (slurp input)))


