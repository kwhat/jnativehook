/* JNativeHook: Global keyboard and mouse listeners for Java.
 * Copyright (C) 2006-2020 Alexander Barker.  All Rights Received.
 * https://github.com/kwhat/jnativehook/
 *
 * JNativeHook is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published
 * by the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * JNativeHook is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */

#include <jni.h>
#include <stdlib.h>

#ifdef JNATIVEHOOK_SCREEN_CAPTURE
#include <screencapture.h>
#endif

#include "jni_Errors.h"
#include "com_github_kwhat_jnativehook_GlobalScreen.h"

JNIEXPORT jintArray JNICALL Java_com_github_kwhat_jnativehook_GlobalScreen_capturePixels(
        JNIEnv *env, jclass clazz, jint x, jint y, jint width, jint height) {
    (void) clazz;
#ifdef JNATIVEHOOK_SCREEN_CAPTURE
    int32_t *pixels = screen_capture_rgb((int16_t) x, (int16_t) y, (uint16_t) width, (uint16_t) height);
    if (pixels == NULL) {
        jni_ThrowException(env, "java/awt/AWTException", "Unable to capture the requested X11 screen region.");
        return NULL;
    }
    jsize count = width * height;
    jintArray result = (*env)->NewIntArray(env, count);
    if (result != NULL) {
        (*env)->SetIntArrayRegion(env, result, 0, count, pixels);
    }
    free(pixels);
    return result;
#else
    (void) x;
    (void) y;
    (void) width;
    (void) height;
    jni_ThrowException(env, "java/lang/UnsupportedOperationException", "This native library was built without X11 screen capture.");
    return NULL;
#endif
}
