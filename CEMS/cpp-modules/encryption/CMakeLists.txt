cmake_minimum_required(VERSION 3.10)
project(AESEncryption)

set(CMAKE_CXX_STANDARD 11)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

# Find OpenSSL
find_package(OpenSSL REQUIRED)

# Include directories
include_directories(include)

# Source files
set(SOURCES
    src/aes_encryption.cpp
)

# Header files
set(HEADERS
    include/aes_encryption.h
)

# Create library
add_library(aes_encryption STATIC ${SOURCES} ${HEADERS})

# Link OpenSSL
target_link_libraries(aes_encryption OpenSSL::SSL OpenSSL::Crypto)

# Installation
install(TARGETS aes_encryption
    LIBRARY DESTINATION lib
    ARCHIVE DESTINATION lib
)

install(FILES ${HEADERS} DESTINATION include)
