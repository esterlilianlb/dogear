(ns dogear.handler
  (:require [cheshire.core :as json]))

(defn handler [event context]
  (println "event:" event)

  {:statusCode 200
   :headers {"Content-Type" "application/json"}
   :body (json/generate-string
           {:message "dogear working"})})
