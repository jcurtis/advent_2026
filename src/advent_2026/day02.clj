(ns day02)

(defn dist [a b]
  ;; pure laziness
  (case [a b]
    [\r \o] 1
    [\r \y] 2
    [\r \g] 3
    [\r \b] 4
    [\r \v] 5
    [\r \r] 6

    [\o \y] 1
    [\o \g] 2
    [\o \b] 3
    [\o \v] 4
    [\o \r] 5
    [\o \o] 6

    [\y \g] 1
    [\y \b] 2
    [\y \v] 3
    [\y \r] 4
    [\y \o] 5
    [\y \y] 6

    [\g \b] 1
    [\g \v] 2
    [\g \r] 3
    [\g \o] 4
    [\g \y] 5
    [\g \g] 6

    [\b \v] 1
    [\b \r] 2
    [\b \o] 3
    [\b \y] 4
    [\b \g] 5
    [\b \b] 6

    [\v \r] 1
    [\v \o] 2
    [\v \y] 3
    [\v \g] 4
    [\v \b] 5
    [\v \v] 6
    0))

(defn solve
  [pos [head & tail]]
  (if (nil? head)
    0
    (+
     (dist pos head)
     (solve head tail))))

(defn solve1 [input] (solve \r input))

(= (solve1 "obbvb") 16)
(= (solve1 "roygbv") 11)
(= (solve1 "vbgyor") 30)
(= (solve1 "vvvvvv") 35)

(solve1 (slurp "input/day02.txt"))

(defn max-dist [pos program]
  (apply max-key #(dist pos %) program))

(defn remove-one [x coll]
  (let [[before after] (split-with #(not= x %) coll)]
    (concat before (rest after))))

(defn calc2
  [pos program]
  (if (empty? program)
    0
    (let [best (max-dist pos program)]
      (+
       (dist pos best)
       (calc2
        best
        (remove-one best program))))))

(defn solve2 [input] (calc2 \r input))

(solve2 "rybryb")

(= (solve2 "rybryb") 32)
(= (solve2 "vrvbvg") 33)
(= (solve2 "groovyyoyo") 55)
(= (solve2 "roygbvroygbvroygbv") 103)

(solve2 (slurp "input/day02.txt"))
