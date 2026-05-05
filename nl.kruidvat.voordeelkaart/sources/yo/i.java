package yo;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;

/* JADX INFO: compiled from: AnnotatedField.java */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends k implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final transient Field f91004c;

    public i(j0 j0Var, Field field, r rVar) {
        super(j0Var, rVar);
        this.f91004c = field;
    }

    @Override // yo.b
    public String d() {
        return this.f91004c.getName();
    }

    @Override // yo.b
    public Class<?> e() {
        return this.f91004c.getType();
    }

    @Override // yo.b
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!ip.h.H(obj, i.class)) {
            return false;
        }
        Field field = ((i) obj).f91004c;
        return field == null ? this.f91004c == null : field.equals(this.f91004c);
    }

    @Override // yo.b
    public ro.k f() {
        return this.f91015a.a(this.f91004c.getGenericType());
    }

    @Override // yo.b
    public int hashCode() {
        return this.f91004c.getName().hashCode();
    }

    @Override // yo.k
    public Class<?> k() {
        return this.f91004c.getDeclaringClass();
    }

    @Override // yo.k
    public Member m() {
        return this.f91004c;
    }

    @Override // yo.k
    public Object n(Object obj) throws IllegalArgumentException {
        try {
            return this.f91004c.get(obj);
        } catch (IllegalAccessException e11) {
            throw new IllegalArgumentException("Failed to getValue() for field " + l() + ": " + e11.getMessage(), e11);
        }
    }

    @Override // yo.k
    public void o(Object obj, Object obj2) throws IllegalArgumentException {
        try {
            this.f91004c.set(obj, obj2);
        } catch (IllegalAccessException e11) {
            throw new IllegalArgumentException("Failed to setValue() for field " + l() + ": " + e11.getMessage(), e11);
        }
    }

    @Override // yo.b
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Field b() {
        return this.f91004c;
    }

    public int r() {
        return this.f91004c.getModifiers();
    }

    public boolean s() {
        return Modifier.isTransient(r());
    }

    @Override // yo.k
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public i p(r rVar) {
        return new i(this.f91015a, this.f91004c, rVar);
    }

    @Override // yo.b
    public String toString() {
        return "[field " + l() + "]";
    }
}
