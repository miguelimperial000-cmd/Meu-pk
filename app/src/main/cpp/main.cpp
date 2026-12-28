#include <jni.h>

extern "C" JNIEXPORT jstring JNICALL
Java_com_meu_pk_MainActivity_mensagem(JNIEnv* env, jobject) {
    return env->NewStringUTF("Funcionou! Ola do C++");
}
