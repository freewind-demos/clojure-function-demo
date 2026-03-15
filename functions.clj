;; Clojure 函数演示
;; 展示 Clojure 中的函数定义和使用

;; 定义一个简单的加法函数
(defn add [a b]
  (+ a b))

;; 定义一个递归函数 - 计算阶乘
(defn factorial [n]
  (if (<= n 1)
    1
    (* n (factorial (dec n)))))

;; 定义一个高阶函数 - 接受函数作为参数
(defn apply-twice [f x]
  (f (f x)))

;; 定义一个匿名函数 (lambda)
(def double-val (fn [x] (* x 2)))

;; 定义一个柯里化风格的函数
(defn multiply [x]
  (fn [y]
    (* x y)))

;; 定义一个可变参数函数
(defn sum [& numbers]
  (reduce + numbers))

;; 定义一个带 pre/post 条件的函数
(defn divide [a b]
  {:pre  [(not (zero? b))]}
  (/ a b))

;; 主测试函数
(defn test-functions []
  (println "=== 基本函数 ===")
  (println "5 + 3 =" (add 5 3))

  (println "\n=== 递归函数 ===")
  (println "5! =" (factorial 5))

  (println "\n=== 高阶函数 ===")
  (println "应用两次 +1: 0 ->" (apply-twice inc 0))
  (println "double 5 =" (double-val 5))

  (println "\n=== 柯里化风格 ===")
  (let [triple (multiply 3)]
    (println "3 * 5 =" (triple 5)))

  (println "\n=== 可变参数 ===")
  (println "sum 1 2 3 4 5 =" (sum 1 2 3 4 5))

  (println "\n=== 带条件的函数 ===")
  (println "10 / 2 =" (divide 10 2)))

;; 执行测试
(test-functions)
