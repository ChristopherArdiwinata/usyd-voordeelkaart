package l50;

import java.util.Map;
import kotlin.KotlinNothingValueException;
import q40.c;

/* JADX INFO: compiled from: typeEnhancement.kt */
/* JADX INFO: loaded from: classes5.dex */
final class f implements q40.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f46203a = new f();

    private f() {
    }

    private final Void b() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    @Override // q40.c
    public Map<t50.f, y50.g<?>> a() {
        b();
        throw new KotlinNothingValueException();
    }

    @Override // q40.c
    public /* bridge */ t50.c e() {
        return c.a.a(this);
    }

    @Override // q40.c
    public p40.g1 g() {
        b();
        throw new KotlinNothingValueException();
    }

    @Override // q40.c
    public k60.t0 getType() {
        b();
        throw new KotlinNothingValueException();
    }

    public String toString() {
        return "[EnhancedType]";
    }
}
