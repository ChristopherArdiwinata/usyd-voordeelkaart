package v40;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import v40.e0;

/* JADX INFO: compiled from: ReflectJavaField.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class w extends y implements k50.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Field f80100a;

    public w(Field member) {
        kotlin.jvm.internal.s.i(member, "member");
        this.f80100a = member;
    }

    @Override // k50.n
    public boolean H() {
        return P().isEnumConstant();
    }

    @Override // k50.n
    public boolean M() {
        return false;
    }

    @Override // v40.y
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public Field P() {
        return this.f80100a;
    }

    @Override // k50.n
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public e0 getType() {
        e0.a aVar = e0.f80064a;
        Type genericType = P().getGenericType();
        kotlin.jvm.internal.s.h(genericType, "getGenericType(...)");
        return aVar.a(genericType);
    }
}
