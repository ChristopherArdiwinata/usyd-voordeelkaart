package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import z30.a;

/* JADX INFO: renamed from: z3.l3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CompositionLocal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0017\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\b\u001a\u00028\u0000H ¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\b\u001a\u00028\u0000H\u0086\u0004¢\u0006\u0004\b\u000e\u0010\rJ\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\b\u001a\u00028\u0000H\u0086\u0004¢\u0006\u0004\b\u000f\u0010\rJ3\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\tH\u0010¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lz3/l3;", "T", "Lz3/j0;", "Lkotlin/Function0;", "defaultFactory", "<init>", "(Lz30/a;)V", "Lz3/m3;", "value", "Lz3/a6;", "f", "(Lz3/m3;)Lz3/a6;", "c", "(Ljava/lang/Object;)Lz3/m3;", "d", "e", "previous", "b", "(Lz3/m3;Lz3/a6;)Lz3/a6;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class AbstractC3870l3<T> extends AbstractC3853j0<T> {
    public AbstractC3870l3(a<? extends T> aVar) {
        super(aVar, null);
    }

    private final InterfaceC3795a6<T> f(C3877m3<T> value) {
        if (!value.getIsDynamic()) {
            return value.c() != null ? new ComputedValueHolder(value.c()) : value.f() != null ? new DynamicValueHolder(value.f()) : new StaticValueHolder(value.d());
        }
        InterfaceC3848i2<T> interfaceC3848i2F = value.f();
        if (interfaceC3848i2F == null) {
            T tG = value.g();
            InterfaceC3830f5<T> interfaceC3830f5E = value.e();
            if (interfaceC3830f5E == null) {
                interfaceC3830f5E = C3837g5.r();
            }
            interfaceC3848i2F = C3837g5.i(tG, interfaceC3830f5E);
        }
        return new DynamicValueHolder(interfaceC3848i2F);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0034 A[PHI: r5
      0x0034: PHI (r5v2 java.lang.Object) = (r5v5 java.lang.Object), (r5v6 java.lang.Object) binds: [B:17:0x0044, B:12:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.AbstractC3853j0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public kotlin.InterfaceC3795a6<T> b(kotlin.C3877m3<T> r4, kotlin.InterfaceC3795a6<T> r5) {
        /*
            r3 = this;
            boolean r0 = r5 instanceof kotlin.DynamicValueHolder
            r1 = 0
            if (r0 == 0) goto L1a
            boolean r0 = r4.getIsDynamic()
            if (r0 == 0) goto L47
            r1 = r5
            z3.f1 r1 = (kotlin.DynamicValueHolder) r1
            z3.i2 r5 = r1.b()
            java.lang.Object r0 = r4.d()
            r5.setValue(r0)
            goto L47
        L1a:
            boolean r0 = r5 instanceof kotlin.StaticValueHolder
            if (r0 == 0) goto L36
            boolean r0 = r4.j()
            if (r0 == 0) goto L47
            java.lang.Object r0 = r4.d()
            z3.v5 r5 = (kotlin.StaticValueHolder) r5
            java.lang.Object r2 = r5.b()
            boolean r0 = kotlin.jvm.internal.s.e(r0, r2)
            if (r0 == 0) goto L47
        L34:
            r1 = r5
            goto L47
        L36:
            boolean r0 = r5 instanceof kotlin.ComputedValueHolder
            if (r0 == 0) goto L47
            z30.l r0 = r4.c()
            z3.v0 r5 = (kotlin.ComputedValueHolder) r5
            z30.l r2 = r5.b()
            if (r0 != r2) goto L47
            goto L34
        L47:
            if (r1 != 0) goto L4e
            z3.a6 r4 = r3.f(r4)
            return r4
        L4e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.AbstractC3870l3.b(z3.m3, z3.a6):z3.a6");
    }

    public abstract C3877m3<T> c(T value);

    public final C3877m3<T> d(T value) {
        return c(value);
    }

    public final C3877m3<T> e(T value) {
        return c(value).h();
    }
}
