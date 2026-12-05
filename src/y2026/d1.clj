(ns y2026.d1
  (:require [clojure.string :as string]
            [clojure.test :as t :refer [deftest]]))

;; PROBLEM LINK https://adventofcode.com/2026/day/1

;; Generator Logic

;; Solution Logic

(defn solve [taker input]
  (apply *
         (map first
              (taker 3
                     (sort-by second
                              (frequencies
                               (map Integer/parseInt (string/split-lines input))))))))

;; Entry Points

(defn generator
  "The generator fn is used to parse your input into. The output of this fn will be passed into each of the solving fns"
  [input]
  input)

;; (defn solve1 [input] (solve take-last (slurp input)))
(defn solve-part-1
  "The solution to part 1. Will be called with the result of the generator"
  [input]
  (solve take-last input))

;; (defn solve2 [input] (solve take (slurp input)))
(defn solve-part-2
  "The solution to part 2. Will be called with the result of the generator"
  [input]
  (solve take input))

;; Tests
;; Use tests to verify your solution. Consider using the sample data provided in the question

(deftest sample-test
  (t/is (= 2 (+ 1 1))))
