package m1;

import androidx.camera.core.impl.k;
import androidx.camera.core.impl.v;

/* JADX INFO: compiled from: TargetConfig.java */
/* JADX INFO: loaded from: classes.dex */
public interface n<T> extends v {
    public static final k.a<String> M = k.a.a("camerax.core.target.name", String.class);
    public static final k.a<Class<?>> N = k.a.a("camerax.core.target.class", Class.class);

    default String Z() {
        return (String) a(M);
    }

    default String w(String str) {
        return (String) g(M, str);
    }
}
