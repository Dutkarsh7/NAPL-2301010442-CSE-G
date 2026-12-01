(import '(java.util ArrayList HashMap))

(defn -main []
  ;; (a) Java Math static methods
  (println (Math/abs -42))
  (println (Math/pow 2 10))

  ;; (b) ArrayList operations
  (let [langs (ArrayList.)]
    (.add langs "Go")
    (.add langs "Clojure")
    (.add langs "Kotlin")

    (println (.size langs))
    (println (.get langs 0))

    ;; (c) HashMap operations
    (let [user-map (HashMap.)]
      (.put user-map "id" 101)
      (println (.get user-map "id")))

    ;; (d) Convert ArrayList to a Clojure vector and print with prn
    (prn (vec langs))))

(-main)
