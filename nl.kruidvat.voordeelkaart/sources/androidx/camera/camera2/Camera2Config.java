package androidx.camera.camera2;

import android.content.Context;
import androidx.camera.camera2.Camera2Config;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.camera.core.impl.e0;
import b1.c0;
import b1.s;
import i1.b0;
import i1.c0;
import i1.u0;
import java.util.Set;
import m1.k;
import u0.k2;
import u0.s2;
import u0.z;

/* JADX INFO: loaded from: classes.dex */
public final class Camera2Config {

    public static final class DefaultProvider implements c0.b {
        @Override // b1.c0.b
        public c0 getCameraXConfig() {
            return Camera2Config.c();
        }
    }

    public static /* synthetic */ e0 a(Context context) {
        return new s2(context);
    }

    public static /* synthetic */ b0 b(Context context, Object obj, Set set) throws InitializationException {
        try {
            return new k2(context, obj, set);
        } catch (CameraUnavailableException e11) {
            throw new InitializationException(e11);
        }
    }

    public static c0 c() {
        c0.a aVar = new c0.a() { // from class: s0.a
            @Override // i1.c0.a
            public final i1.c0 a(Context context, u0 u0Var, s sVar, long j11, b1.c0 c0Var, k kVar) {
                return new z(context, u0Var, sVar, j11, c0Var, kVar);
            }
        };
        b0.a aVar2 = new b0.a() { // from class: s0.b
            @Override // i1.b0.a
            public final b0 a(Context context, Object obj, Set set) {
                return Camera2Config.b(context, obj, set);
            }
        };
        return new c0.a().c(aVar).e(aVar2).i(new e0.c() { // from class: s0.c
            @Override // androidx.camera.core.impl.e0.c
            public final e0 a(Context context) {
                return Camera2Config.a(context);
            }
        }).d(0).f(true).a();
    }
}
