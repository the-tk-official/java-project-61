.PHONY: build

lint-check:
	./gradlew spotlessCheck

lint-fix:
	./gradlew spotlessApply

build:
	./gradlew build

install-dist:
	./gradlew installDist

run-dist:
	./build/install/app/bin/app
