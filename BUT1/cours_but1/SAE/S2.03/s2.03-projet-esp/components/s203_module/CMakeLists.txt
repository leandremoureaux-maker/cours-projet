idf_component_register(SRCS "net/espnow.c"
					"net/linkaddr.c"
					"graphics/graphics.cpp"
					"log/log.c"
                    INCLUDE_DIRS "."
                    PRIV_REQUIRES esp_wifi lvgl LovyanGFX)
