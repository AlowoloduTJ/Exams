cmake_minimum_required(VERSION 3.10)
project(QuestionRandomizer)

set(CMAKE_CXX_STANDARD 11)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

include_directories(include)

set(SOURCES
    src/question_randomizer.cpp
    src/fisher_yates.cpp
)

set(HEADERS
    include/question_randomizer.h
    include/fisher_yates.h
)

add_library(question_randomizer STATIC ${SOURCES} ${HEADERS})

install(TARGETS question_randomizer
    LIBRARY DESTINATION lib
    ARCHIVE DESTINATION lib
)

install(FILES ${HEADERS} DESTINATION include)
