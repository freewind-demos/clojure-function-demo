# Clojure 函数演示

这是一个 Clojure 程序，展示了函数式编程的各种特性。

## 代码说明

### 基本函数
```clojure
(defn add [a b]
  (+ a b))
```
使用 `defn` 关键字定义函数。

### 递归函数
```clojure
(defn factorial [n]
  (if (<= n 1)
    1
    (* n (factorial (dec n)))))
```
Clojure 支持尾递归优化。

### 高阶函数
```clojure
(defn apply-twice [f x]
  (f (f x)))
```
函数可以接受其他函数作为参数。

### 匿名函数
```clojure
(def double (fn [x] (* x 2)))
```
使用 `fn` 创建匿名函数。

### 柯里化风格
```clojure
(defn multiply [x]
  (fn [y]
    (* x y)))
```
返回函数的函数实现柯里化。

### 可变参数
```clojure
(defn sum [& numbers]
  (reduce + numbers))
```
`&` 收集剩余参数为序列。

### 前后置条件
```clojure
(defn divide [a b]
  {:pre  [(not= b 0)]
   :post [(float? %)]
   (/ a b)})
```
`:pre` 和 `:post` 验证输入输出。

## 运行方式

```bash
clj -M functions.clj
```

## 运行结果

```
=== 基本函数 ===
5 + 3 = 8

=== 递归函数 ===
5! = 120

=== 高阶函数 ===
应用两次 +1: 0 -> 2
double 5 = 10

=== 柯里化风格 ===
3 * 5 = 15

=== 可变参数 ===
sum 1 2 3 4 5 = 15

=== 带条件的函数 ===
10 / 2 = 5.0
```
