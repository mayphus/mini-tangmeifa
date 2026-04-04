(ns tangmeifa-mini.app)

(defn init []
  (js/App (clj->js {:globalData {}
                    :onLaunch (fn [] (js/console.log "App launched!"))})))

(init)
