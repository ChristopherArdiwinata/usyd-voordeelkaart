package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.db;
import com.google.android.gms.internal.measurement.za;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class db<MessageType extends db<MessageType, BuilderType>, BuilderType extends za<MessageType, BuilderType>> extends p9<MessageType, BuilderType> {
    private static final Map zzd = new ConcurrentHashMap();
    private int zzb = -1;
    protected gd zzc = gd.a();

    protected static mb A(mb mbVar) {
        int size = mbVar.size();
        return mbVar.i0(size + size);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean C(db dbVar, boolean z11) {
        byte bByteValue = ((Byte) dbVar.D(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zD = rc.a().b(dbVar.getClass()).d(dbVar);
        if (z11) {
            dbVar.D(2, true != zD ? null : dbVar, null);
        }
        return zD;
    }

    private final int j(uc ucVar) {
        return rc.a().b(getClass()).a(this);
    }

    static db s(Class cls) {
        Map map = zzd;
        db dbVar = (db) map.get(cls);
        if (dbVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                dbVar = (db) map.get(cls);
            } catch (ClassNotFoundException e11) {
                throw new IllegalStateException("Class initialization cannot fail.", e11);
            }
        }
        if (dbVar != null) {
            return dbVar;
        }
        db dbVar2 = (db) ((db) md.h(cls)).D(6, null, null);
        if (dbVar2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, dbVar2);
        return dbVar2;
    }

    protected static void t(Class cls, db dbVar) {
        dbVar.l();
        zzd.put(cls, dbVar);
    }

    protected static Object u(jc jcVar, String str, Object[] objArr) {
        return new tc(jcVar, str, objArr);
    }

    static Object v(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e11) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e11);
        } catch (InvocationTargetException e12) {
            Throwable cause = e12.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static kb w() {
        return eb.b();
    }

    protected static lb x() {
        return xb.b();
    }

    protected static lb y(lb lbVar) {
        int size = lbVar.size();
        return lbVar.i0(size + size);
    }

    protected static mb z() {
        return sc.b();
    }

    protected abstract Object D(int i11, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.measurement.jc
    public final int a() {
        if (k()) {
            int iJ = j(null);
            if (iJ >= 0) {
                return iJ;
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(iJ).length() + 42);
            sb2.append("serialized size must be non-negative, was ");
            sb2.append(iJ);
            throw new IllegalStateException(sb2.toString());
        }
        int i11 = this.zzb & Integer.MAX_VALUE;
        if (i11 != Integer.MAX_VALUE) {
            return i11;
        }
        int iJ2 = j(null);
        if (iJ2 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | iJ2;
            return iJ2;
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(iJ2).length() + 42);
        sb3.append("serialized size must be non-negative, was ");
        sb3.append(iJ2);
        throw new IllegalStateException(sb3.toString());
    }

    @Override // com.google.android.gms.internal.measurement.jc
    public final void c(ja jaVar) throws IOException {
        rc.a().b(getClass()).g(this, ka.M(jaVar));
    }

    @Override // com.google.android.gms.internal.measurement.jc
    public final /* synthetic */ ic d() {
        return (za) D(5, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.kc
    public final boolean e() {
        return C(this, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return rc.a().b(getClass()).h(this, (db) obj);
    }

    @Override // com.google.android.gms.internal.measurement.p9
    final int g(uc ucVar) {
        if (k()) {
            int iA = ucVar.a(this);
            if (iA >= 0) {
                return iA;
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(iA).length() + 42);
            sb2.append("serialized size must be non-negative, was ");
            sb2.append(iA);
            throw new IllegalStateException(sb2.toString());
        }
        int i11 = this.zzb & Integer.MAX_VALUE;
        if (i11 != Integer.MAX_VALUE) {
            return i11;
        }
        int iA2 = ucVar.a(this);
        if (iA2 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | iA2;
            return iA2;
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(iA2).length() + 42);
        sb3.append("serialized size must be non-negative, was ");
        sb3.append(iA2);
        throw new IllegalStateException(sb3.toString());
    }

    public final int hashCode() {
        if (k()) {
            return n();
        }
        int i11 = this.zza;
        if (i11 != 0) {
            return i11;
        }
        int iN = n();
        this.zza = iN;
        return iN;
    }

    @Override // com.google.android.gms.internal.measurement.kc
    public final /* synthetic */ jc i() {
        return (db) D(6, null, null);
    }

    final boolean k() {
        return (this.zzb & Integer.MIN_VALUE) != 0;
    }

    final void l() {
        this.zzb &= Integer.MAX_VALUE;
    }

    final db m() {
        return (db) D(4, null, null);
    }

    final int n() {
        return rc.a().b(getClass()).b(this);
    }

    protected final void o() {
        rc.a().b(getClass()).e(this);
        l();
    }

    protected final za p() {
        return (za) D(5, null, null);
    }

    public final za q() {
        za zaVar = (za) D(5, null, null);
        zaVar.t(this);
        return zaVar;
    }

    final void r(int i11) {
        this.zzb = (this.zzb & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final String toString() {
        return lc.a(this, super.toString());
    }
}
