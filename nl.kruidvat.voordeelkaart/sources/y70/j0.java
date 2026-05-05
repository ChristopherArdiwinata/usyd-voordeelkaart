package y70;

import com.adyen.checkout.components.core.Address;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import x70.JsonConfiguration;

/* JADX INFO: compiled from: StreamingJsonEncoder.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fB1\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t¢\u0006\u0004\b\u000b\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010!\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e2\u0006\u0010 \u001a\u00028\u0000H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020#2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b(\u0010\u001cJA\u0010*\u001a\u00020\u0013\"\b\b\u0000\u0010\u001d*\u00020)2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e2\b\u0010 \u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020,2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0013H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001aH\u0016¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00132\u0006\u0010 \u001a\u000203H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u00132\u0006\u0010 \u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u0018H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u00132\u0006\u0010 \u001a\u00020;H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\u00132\u0006\u0010 \u001a\u00020>H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\u00132\u0006\u0010 \u001a\u00020AH\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u00020\u00132\u0006\u0010 \u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u0010H\u0016¢\u0006\u0004\bG\u0010HJ\u001f\u0010J\u001a\u00020\u00132\u0006\u0010I\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\bJ\u0010KR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010LR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010QR\u001e\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010RR\u001a\u0010W\u001a\u00020S8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bM\u0010VR\u0014\u0010[\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010]\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010\\R\u0018\u0010_\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010^R\u0018\u0010`\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010^¨\u0006a"}, d2 = {"Ly70/j0;", "Lx70/s;", "Lv70/b;", "Ly70/h;", "composer", "Lx70/b;", "json", "Ly70/q0;", "mode", "", "modeReuseCache", "<init>", "(Ly70/h;Lx70/b;Ly70/q0;[Lx70/s;)V", "Ly70/t;", "output", "(Ly70/t;Lx70/b;Ly70/q0;[Lx70/s;)V", "", "discriminator", "serialName", "Ll30/j0;", "J", "(Ljava/lang/String;Ljava/lang/String;)V", "Lu70/f;", "descriptor", "", "index", "", "r", "(Lu70/f;I)Z", "T", "Ls70/i;", "serializer", "value", "l", "(Ls70/i;Ljava/lang/Object;)V", "Lv70/d;", "d", "(Lu70/f;)Lv70/d;", "a", "(Lu70/f;)V", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "", "g", "(Lu70/f;ILs70/i;Ljava/lang/Object;)V", "Lv70/f;", "C", "(Lu70/f;)Lv70/f;", "t", "()V", "v", "(Z)V", "", "i", "(B)V", "", "u", "(S)V", m20.a.f49006c, "(I)V", "", "o", "(J)V", "", "x", "(F)V", "", "h", "(D)V", "", "y", "(C)V", "F", "(Ljava/lang/String;)V", "enumDescriptor", "k", "(Lu70/f;I)V", "Ly70/h;", "b", "Lx70/b;", "c", "()Lx70/b;", "Ly70/q0;", "[Lx70/s;", "Lz70/c;", "e", "Lz70/c;", "()Lz70/c;", "serializersModule", "Lx70/f;", "f", "Lx70/f;", "configuration", "Z", "forceQuoting", "Ljava/lang/String;", "polymorphicDiscriminator", "polymorphicSerialName", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j0 extends v70.b implements x70.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final h composer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final x70.b json;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final q0 mode;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final x70.s[] modeReuseCache;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final z70.c serializersModule;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final JsonConfiguration configuration;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean forceQuoting;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private String polymorphicDiscriminator;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String polymorphicSerialName;

    /* JADX INFO: compiled from: StreamingJsonEncoder.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f90182a;

        static {
            int[] iArr = new int[q0.values().length];
            try {
                iArr[q0.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[q0.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[q0.POLY_OBJ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f90182a = iArr;
        }
    }

    public j0(h composer, x70.b json, q0 mode, x70.s[] sVarArr) {
        kotlin.jvm.internal.s.i(composer, "composer");
        kotlin.jvm.internal.s.i(json, "json");
        kotlin.jvm.internal.s.i(mode, "mode");
        this.composer = composer;
        this.json = json;
        this.mode = mode;
        this.modeReuseCache = sVarArr;
        this.serializersModule = getJson().getSerializersModule();
        this.configuration = getJson().getConfiguration();
        int iOrdinal = mode.ordinal();
        if (sVarArr != null) {
            x70.s sVar = sVarArr[iOrdinal];
            if (sVar == null && sVar == this) {
                return;
            }
            sVarArr[iOrdinal] = this;
        }
    }

    private final void J(String discriminator, String serialName) {
        this.composer.c();
        F(discriminator);
        this.composer.f(':');
        this.composer.p();
        F(serialName);
    }

    @Override // v70.b, v70.f
    public v70.f C(u70.f descriptor) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        if (k0.b(descriptor)) {
            h oVar = this.composer;
            if (!(oVar instanceof o)) {
                oVar = new o(oVar.writer, this.forceQuoting);
            }
            return new j0(oVar, getJson(), this.mode, (x70.s[]) null);
        }
        if (k0.a(descriptor)) {
            h iVar = this.composer;
            if (!(iVar instanceof i)) {
                iVar = new i(iVar.writer, this.forceQuoting);
            }
            return new j0(iVar, getJson(), this.mode, (x70.s[]) null);
        }
        if (this.polymorphicDiscriminator == null) {
            return super.C(descriptor);
        }
        this.polymorphicSerialName = descriptor.getSerialName();
        return this;
    }

    @Override // v70.b, v70.f
    public void D(int value) {
        if (this.forceQuoting) {
            F(String.valueOf(value));
        } else {
            this.composer.i(value);
        }
    }

    @Override // v70.b, v70.f
    public void F(String value) {
        kotlin.jvm.internal.s.i(value, "value");
        this.composer.n(value);
    }

    @Override // v70.b
    public boolean H(u70.f descriptor, int index) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        int i11 = a.f90182a[this.mode.ordinal()];
        if (i11 != 1) {
            boolean z11 = false;
            if (i11 != 2) {
                if (i11 != 3) {
                    if (!this.composer.getWritingFirst()) {
                        this.composer.f(',');
                    }
                    this.composer.c();
                    F(y.h(descriptor, getJson(), index));
                    this.composer.f(':');
                    this.composer.p();
                } else {
                    if (index == 0) {
                        this.forceQuoting = true;
                    }
                    if (index == 1) {
                        this.composer.f(',');
                        this.composer.p();
                        this.forceQuoting = false;
                    }
                }
            } else if (this.composer.getWritingFirst()) {
                this.forceQuoting = true;
                this.composer.c();
            } else {
                if (index % 2 == 0) {
                    this.composer.f(',');
                    this.composer.c();
                    z11 = true;
                } else {
                    this.composer.f(':');
                    this.composer.p();
                }
                this.forceQuoting = z11;
            }
        } else {
            if (!this.composer.getWritingFirst()) {
                this.composer.f(',');
            }
            this.composer.c();
        }
        return true;
    }

    @Override // v70.b, v70.d
    public void a(u70.f descriptor) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        if (this.mode.end != 0) {
            this.composer.q();
            this.composer.d();
            this.composer.f(this.mode.end);
        }
    }

    @Override // v70.f
    /* JADX INFO: renamed from: b, reason: from getter */
    public z70.c getSerializersModule() {
        return this.serializersModule;
    }

    @Override // x70.s
    /* JADX INFO: renamed from: c, reason: from getter */
    public x70.b getJson() {
        return this.json;
    }

    @Override // v70.b, v70.f
    public v70.d d(u70.f descriptor) {
        x70.s sVar;
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        q0 q0VarB = r0.b(getJson(), descriptor);
        char c11 = q0VarB.begin;
        if (c11 != 0) {
            this.composer.f(c11);
            this.composer.b();
        }
        String str = this.polymorphicDiscriminator;
        if (str != null) {
            String serialName = this.polymorphicSerialName;
            if (serialName == null) {
                serialName = descriptor.getSerialName();
            }
            J(str, serialName);
            this.polymorphicDiscriminator = null;
            this.polymorphicSerialName = null;
        }
        if (this.mode == q0VarB) {
            return this;
        }
        x70.s[] sVarArr = this.modeReuseCache;
        return (sVarArr == null || (sVar = sVarArr[q0VarB.ordinal()]) == null) ? new j0(this.composer, getJson(), q0VarB, this.modeReuseCache) : sVar;
    }

    @Override // v70.b, v70.d
    public <T> void g(u70.f descriptor, int index, s70.i<? super T> serializer, T value) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        kotlin.jvm.internal.s.i(serializer, "serializer");
        if (value != null || this.configuration.getExplicitNulls()) {
            super.g(descriptor, index, serializer, value);
        }
    }

    @Override // v70.b, v70.f
    public void h(double value) {
        if (this.forceQuoting) {
            F(String.valueOf(value));
        } else {
            this.composer.g(value);
        }
        if (!this.configuration.getAllowSpecialFloatingPointValues() && Math.abs(value) > Double.MAX_VALUE) {
            throw w.b(Double.valueOf(value), this.composer.writer.toString());
        }
    }

    @Override // v70.b, v70.f
    public void i(byte value) {
        if (this.forceQuoting) {
            F(String.valueOf((int) value));
        } else {
            this.composer.e(value);
        }
    }

    @Override // v70.b, v70.f
    public void k(u70.f enumDescriptor, int index) {
        kotlin.jvm.internal.s.i(enumDescriptor, "enumDescriptor");
        F(enumDescriptor.e(index));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
    @Override // v70.b, v70.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> void l(s70.i<? super T> r4, T r5) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y70.j0.l(s70.i, java.lang.Object):void");
    }

    @Override // v70.b, v70.f
    public void o(long value) {
        if (this.forceQuoting) {
            F(String.valueOf(value));
        } else {
            this.composer.j(value);
        }
    }

    @Override // v70.b, v70.d
    public boolean r(u70.f descriptor, int index) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        return this.configuration.getEncodeDefaults();
    }

    @Override // v70.f
    public void t() {
        this.composer.k(Address.ADDRESS_NULL_PLACEHOLDER);
    }

    @Override // v70.b, v70.f
    public void u(short value) {
        if (this.forceQuoting) {
            F(String.valueOf((int) value));
        } else {
            this.composer.l(value);
        }
    }

    @Override // v70.b, v70.f
    public void v(boolean value) {
        if (this.forceQuoting) {
            F(String.valueOf(value));
        } else {
            this.composer.m(value);
        }
    }

    @Override // v70.b, v70.f
    public void x(float value) {
        if (this.forceQuoting) {
            F(String.valueOf(value));
        } else {
            this.composer.h(value);
        }
        if (!this.configuration.getAllowSpecialFloatingPointValues() && Math.abs(value) > Float.MAX_VALUE) {
            throw w.b(Float.valueOf(value), this.composer.writer.toString());
        }
    }

    @Override // v70.b, v70.f
    public void y(char value) {
        F(String.valueOf(value));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j0(t output, x70.b json, q0 mode, x70.s[] modeReuseCache) {
        this(q.a(output, json), json, mode, modeReuseCache);
        kotlin.jvm.internal.s.i(output, "output");
        kotlin.jvm.internal.s.i(json, "json");
        kotlin.jvm.internal.s.i(mode, "mode");
        kotlin.jvm.internal.s.i(modeReuseCache, "modeReuseCache");
    }
}
