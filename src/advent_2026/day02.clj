(ns day02
  (:require [clojure.string :as str]))

(def waypoints (cycle "roygbv"))

(defn solve1 [input]
  println input)

(let [[head tail] (split-with (partial not= \g) waypoints)]
  head)

(def test1
  (= (solve1 "obbvb") 16))
(def test2
  (= (solve1 "roygbv") 11))
(def test3
  (= (solve1 "vbgyor") 30))
(def test4
  (= (solve1 "vvvvvv") 35))
