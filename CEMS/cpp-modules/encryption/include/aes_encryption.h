#ifndef AES_ENCRYPTION_H
#define AES_ENCRYPTION_H

#include <vector>

std::vector<unsigned char> AES256Encrypt(const std::vector<unsigned char>& plaintext, 
                                         const std::vector<unsigned char>& key);

std::vector<unsigned char> AES256Decrypt(const std::vector<unsigned char>& ciphertext, 
                                         const std::vector<unsigned char>& key);

#endif // AES_ENCRYPTION_H
