cmake_minimum_required(VERSION 3.10)
project(VarianceCalculator)

set(CMAKE_CXX_STANDARD 11)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

include_directories(include)

set(SOURCES
    src/variance_calculator.cpp
)

set(HEADERS
    include/variance_calculator.h
)

add_library(variance_calculator STATIC ${SOURCES} ${HEADERS})

install(TARGETS variance_calculator
    LIBRARY DESTINATION lib
    ARCHIVE DESTINATION lib
)

install(FILES ${HEADERS} DESTINATION include)
