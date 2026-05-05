package y70;

import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.SerializationException;
import u70.l;
import u70.m;
import w70.n1;
import x70.JsonConfiguration;

/* JADX INFO: compiled from: TreeJsonDecoder.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0013J#\u0010\u001b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020&2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0007H$¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020/2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010.\u001a\u00020!H\u0014¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020)2\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u0002042\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u0002072\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020/2\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020<2\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020?2\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020B2\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020E2\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\bH\u0010\u0016J\u001f\u0010K\u001a\u00020J2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010I\u001a\u00020!H\u0014¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020J2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\bM\u0010NR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010O\u001a\u0004\bP\u0010QR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010R\u001a\u0004\bS\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0004X\u0084\u0004¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u0014\u0010[\u001a\u00020X8\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010_\u001a\u00020\\8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^\u0082\u0001\u0003`ab¨\u0006c"}, d2 = {"Ly70/c;", "Lw70/n1;", "Lx70/g;", "Lx70/b;", "json", "Lx70/h;", "value", "", "polymorphicDiscriminator", "<init>", "(Lx70/b;Lx70/h;Ljava/lang/String;)V", "Lx70/e0;", "literal", "primitive", "tag", "", "C0", "(Lx70/e0;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Void;", "n0", "()Lx70/h;", "currentTag", "B0", "(Ljava/lang/String;)Ljava/lang/String;", "e", "T", "Ls70/a;", "deserializer", "u", "(Ls70/a;)Ljava/lang/Object;", "parentName", "childName", "f0", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lu70/f;", "descriptor", "Lv70/c;", "d", "(Lu70/f;)Lv70/c;", "Ll30/j0;", "a", "(Lu70/f;)V", "", "E", "()Z", "m0", "(Ljava/lang/String;)Lx70/h;", "enumDescriptor", "", "s0", "(Ljava/lang/String;Lu70/f;)I", "o0", "(Ljava/lang/String;)Z", "", "p0", "(Ljava/lang/String;)B", "", "x0", "(Ljava/lang/String;)S", "v0", "(Ljava/lang/String;)I", "", "w0", "(Ljava/lang/String;)J", "", "t0", "(Ljava/lang/String;)F", "", "r0", "(Ljava/lang/String;)D", "", "q0", "(Ljava/lang/String;)C", "y0", "inlineDescriptor", "Lv70/e;", "u0", "(Ljava/lang/String;Lu70/f;)Lv70/e;", m20.a.f49006c, "(Lu70/f;)Lv70/e;", "Lx70/b;", "c", "()Lx70/b;", "Lx70/h;", "A0", "f", "Ljava/lang/String;", "z0", "()Ljava/lang/String;", "Lx70/f;", "g", "Lx70/f;", "configuration", "Lz70/c;", "b", "()Lz70/c;", "serializersModule", "Ly70/a0;", "Ly70/d0;", "Ly70/e0;", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
abstract class c extends n1 implements x70.g {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final x70.b json;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final x70.h value;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String polymorphicDiscriminator;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    protected final JsonConfiguration configuration;

    public /* synthetic */ c(x70.b bVar, x70.h hVar, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, hVar, str);
    }

    private final Void C0(x70.e0 literal, String primitive, String tag) {
        StringBuilder sb2;
        String str;
        if (x60.r.V(primitive, "i", false, 2, null)) {
            sb2 = new StringBuilder();
            str = "an ";
        } else {
            sb2 = new StringBuilder();
            str = "a ";
        }
        sb2.append(str);
        sb2.append(primitive);
        throw w.e(-1, "Failed to parse literal '" + literal + "' as " + sb2.toString() + " value at element: " + B0(tag), n0().toString());
    }

    public abstract x70.h A0();

    public final String B0(String currentTag) {
        kotlin.jvm.internal.s.i(currentTag, "currentTag");
        return j0() + com.modiface.mfecommon.utils.h.f20778d + currentTag;
    }

    @Override // w70.y2, v70.e
    public v70.e D(u70.f descriptor) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        return Z() != null ? super.D(descriptor) : new a0(getJson(), A0(), this.polymorphicDiscriminator).D(descriptor);
    }

    @Override // v70.e
    public boolean E() {
        return !(n0() instanceof x70.y);
    }

    @Override // v70.c
    public void a(u70.f descriptor) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
    }

    @Override // v70.c
    /* JADX INFO: renamed from: b */
    public z70.c getSerializersModule() {
        return getJson().getSerializersModule();
    }

    @Override // x70.g
    /* JADX INFO: renamed from: c, reason: from getter */
    public x70.b getJson() {
        return this.json;
    }

    @Override // v70.e
    public v70.c d(u70.f descriptor) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        x70.h hVarN0 = n0();
        u70.l kind = descriptor.getKind();
        if (kotlin.jvm.internal.s.e(kind, m.b.f75373a) || (kind instanceof u70.d)) {
            x70.b json = getJson();
            String serialName = descriptor.getSerialName();
            if (hVarN0 instanceof x70.c) {
                return new e0(json, (x70.c) hVarN0);
            }
            throw w.e(-1, "Expected " + kotlin.jvm.internal.o0.c(x70.c.class).u() + ", but had " + kotlin.jvm.internal.o0.c(hVarN0.getClass()).u() + " as the serialized body of " + serialName + " at element: " + j0(), hVarN0.toString());
        }
        if (!kotlin.jvm.internal.s.e(kind, m.c.f75374a)) {
            x70.b json2 = getJson();
            String serialName2 = descriptor.getSerialName();
            if (hVarN0 instanceof x70.b0) {
                return new d0(json2, (x70.b0) hVarN0, this.polymorphicDiscriminator, null, 8, null);
            }
            throw w.e(-1, "Expected " + kotlin.jvm.internal.o0.c(x70.b0.class).u() + ", but had " + kotlin.jvm.internal.o0.c(hVarN0.getClass()).u() + " as the serialized body of " + serialName2 + " at element: " + j0(), hVarN0.toString());
        }
        x70.b json3 = getJson();
        u70.f fVarA = r0.a(descriptor.g(0), json3.getSerializersModule());
        u70.l kind2 = fVarA.getKind();
        if ((kind2 instanceof u70.e) || kotlin.jvm.internal.s.e(kind2, l.b.f75371a)) {
            x70.b json4 = getJson();
            String serialName3 = descriptor.getSerialName();
            if (hVarN0 instanceof x70.b0) {
                return new f0(json4, (x70.b0) hVarN0);
            }
            throw w.e(-1, "Expected " + kotlin.jvm.internal.o0.c(x70.b0.class).u() + ", but had " + kotlin.jvm.internal.o0.c(hVarN0.getClass()).u() + " as the serialized body of " + serialName3 + " at element: " + j0(), hVarN0.toString());
        }
        if (!json3.getConfiguration().getAllowStructuredMapKeys()) {
            throw w.c(fVarA);
        }
        x70.b json5 = getJson();
        String serialName4 = descriptor.getSerialName();
        if (hVarN0 instanceof x70.c) {
            return new e0(json5, (x70.c) hVarN0);
        }
        throw w.e(-1, "Expected " + kotlin.jvm.internal.o0.c(x70.c.class).u() + ", but had " + kotlin.jvm.internal.o0.c(hVarN0.getClass()).u() + " as the serialized body of " + serialName4 + " at element: " + j0(), hVarN0.toString());
    }

    @Override // x70.g
    public x70.h e() {
        return n0();
    }

    @Override // w70.n1
    protected String f0(String parentName, String childName) {
        kotlin.jvm.internal.s.i(parentName, "parentName");
        kotlin.jvm.internal.s.i(childName, "childName");
        return childName;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract x70.h m0(String tag);

    protected final x70.h n0() {
        x70.h hVarM0;
        String strZ = Z();
        return (strZ == null || (hVarM0 = m0(strZ)) == null) ? A0() : hVarM0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.y2
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public boolean O(String tag) {
        kotlin.jvm.internal.s.i(tag, "tag");
        x70.h hVarM0 = m0(tag);
        if (hVarM0 instanceof x70.e0) {
            x70.e0 e0Var = (x70.e0) hVarM0;
            try {
                Boolean boolD = x70.j.d(e0Var);
                if (boolD != null) {
                    return boolD.booleanValue();
                }
                C0(e0Var, "boolean", tag);
                throw new KotlinNothingValueException();
            } catch (IllegalArgumentException unused) {
                C0(e0Var, "boolean", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw w.e(-1, "Expected " + kotlin.jvm.internal.o0.c(x70.e0.class).u() + ", but had " + kotlin.jvm.internal.o0.c(hVarM0.getClass()).u() + " as the serialized body of boolean at element: " + B0(tag), hVarM0.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.y2
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public byte P(String tag) {
        kotlin.jvm.internal.s.i(tag, "tag");
        x70.h hVarM0 = m0(tag);
        if (hVarM0 instanceof x70.e0) {
            x70.e0 e0Var = (x70.e0) hVarM0;
            try {
                long jK = x70.j.k(e0Var);
                Byte bValueOf = (-128 > jK || jK > 127) ? null : Byte.valueOf((byte) jK);
                if (bValueOf != null) {
                    return bValueOf.byteValue();
                }
                C0(e0Var, "byte", tag);
                throw new KotlinNothingValueException();
            } catch (IllegalArgumentException unused) {
                C0(e0Var, "byte", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw w.e(-1, "Expected " + kotlin.jvm.internal.o0.c(x70.e0.class).u() + ", but had " + kotlin.jvm.internal.o0.c(hVarM0.getClass()).u() + " as the serialized body of byte at element: " + B0(tag), hVarM0.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.y2
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public char Q(String tag) {
        kotlin.jvm.internal.s.i(tag, "tag");
        x70.h hVarM0 = m0(tag);
        if (hVarM0 instanceof x70.e0) {
            x70.e0 e0Var = (x70.e0) hVarM0;
            try {
                return x60.r.q1(e0Var.getContent());
            } catch (IllegalArgumentException unused) {
                C0(e0Var, "char", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw w.e(-1, "Expected " + kotlin.jvm.internal.o0.c(x70.e0.class).u() + ", but had " + kotlin.jvm.internal.o0.c(hVarM0.getClass()).u() + " as the serialized body of char at element: " + B0(tag), hVarM0.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.y2
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public double R(String tag) {
        kotlin.jvm.internal.s.i(tag, "tag");
        x70.h hVarM0 = m0(tag);
        if (hVarM0 instanceof x70.e0) {
            x70.e0 e0Var = (x70.e0) hVarM0;
            try {
                double dF = x70.j.f(e0Var);
                if (getJson().getConfiguration().getAllowSpecialFloatingPointValues() || Math.abs(dF) <= Double.MAX_VALUE) {
                    return dF;
                }
                throw w.a(Double.valueOf(dF), tag, n0().toString());
            } catch (IllegalArgumentException unused) {
                C0(e0Var, "double", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw w.e(-1, "Expected " + kotlin.jvm.internal.o0.c(x70.e0.class).u() + ", but had " + kotlin.jvm.internal.o0.c(hVarM0.getClass()).u() + " as the serialized body of double at element: " + B0(tag), hVarM0.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.y2
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public int S(String tag, u70.f enumDescriptor) {
        kotlin.jvm.internal.s.i(tag, "tag");
        kotlin.jvm.internal.s.i(enumDescriptor, "enumDescriptor");
        x70.b json = getJson();
        x70.h hVarM0 = m0(tag);
        String serialName = enumDescriptor.getSerialName();
        if (hVarM0 instanceof x70.e0) {
            return y.l(enumDescriptor, json, ((x70.e0) hVarM0).getContent(), null, 4, null);
        }
        throw w.e(-1, "Expected " + kotlin.jvm.internal.o0.c(x70.e0.class).u() + ", but had " + kotlin.jvm.internal.o0.c(hVarM0.getClass()).u() + " as the serialized body of " + serialName + " at element: " + B0(tag), hVarM0.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.y2
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public float T(String tag) {
        kotlin.jvm.internal.s.i(tag, "tag");
        x70.h hVarM0 = m0(tag);
        if (hVarM0 instanceof x70.e0) {
            x70.e0 e0Var = (x70.e0) hVarM0;
            try {
                float fG = x70.j.g(e0Var);
                if (getJson().getConfiguration().getAllowSpecialFloatingPointValues() || Math.abs(fG) <= Float.MAX_VALUE) {
                    return fG;
                }
                throw w.a(Float.valueOf(fG), tag, n0().toString());
            } catch (IllegalArgumentException unused) {
                C0(e0Var, "float", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw w.e(-1, "Expected " + kotlin.jvm.internal.o0.c(x70.e0.class).u() + ", but had " + kotlin.jvm.internal.o0.c(hVarM0.getClass()).u() + " as the serialized body of float at element: " + B0(tag), hVarM0.toString());
    }

    @Override // w70.y2, v70.e
    public <T> T u(s70.a<? extends T> deserializer) {
        x70.e0 e0VarI;
        kotlin.jvm.internal.s.i(deserializer, "deserializer");
        if (!(deserializer instanceof w70.b) || getJson().getConfiguration().getUseArrayPolymorphism()) {
            return deserializer.d(this);
        }
        w70.b bVar = (w70.b) deserializer;
        String strD = h0.d(bVar.getDescriptor(), getJson());
        x70.h hVarE = e();
        String serialName = bVar.getDescriptor().getSerialName();
        if (hVarE instanceof x70.b0) {
            x70.b0 b0Var = (x70.b0) hVarE;
            x70.h hVar = (x70.h) b0Var.get(strD);
            try {
                s70.a aVarA = s70.g.a((w70.b) deserializer, this, (hVar == null || (e0VarI = x70.j.i(hVar)) == null) ? null : x70.j.e(e0VarI));
                kotlin.jvm.internal.s.g(aVarA, "null cannot be cast to non-null type kotlinx.serialization.DeserializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.decodeSerializableValuePolymorphic>");
                return (T) p0.a(getJson(), strD, b0Var, aVarA);
            } catch (SerializationException e11) {
                String message = e11.getMessage();
                kotlin.jvm.internal.s.f(message);
                throw w.e(-1, message, b0Var.toString());
            }
        }
        throw w.e(-1, "Expected " + kotlin.jvm.internal.o0.c(x70.b0.class).u() + ", but had " + kotlin.jvm.internal.o0.c(hVarE.getClass()).u() + " as the serialized body of " + serialName + " at element: " + j0(), hVarE.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.y2
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public v70.e U(String tag, u70.f inlineDescriptor) {
        kotlin.jvm.internal.s.i(tag, "tag");
        kotlin.jvm.internal.s.i(inlineDescriptor, "inlineDescriptor");
        if (!k0.b(inlineDescriptor)) {
            return super.U(tag, inlineDescriptor);
        }
        x70.b json = getJson();
        x70.h hVarM0 = m0(tag);
        String serialName = inlineDescriptor.getSerialName();
        if (hVarM0 instanceof x70.e0) {
            return new u(m0.a(json, ((x70.e0) hVarM0).getContent()), getJson());
        }
        throw w.e(-1, "Expected " + kotlin.jvm.internal.o0.c(x70.e0.class).u() + ", but had " + kotlin.jvm.internal.o0.c(hVarM0.getClass()).u() + " as the serialized body of " + serialName + " at element: " + B0(tag), hVarM0.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.y2
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public int V(String tag) {
        kotlin.jvm.internal.s.i(tag, "tag");
        x70.h hVarM0 = m0(tag);
        if (hVarM0 instanceof x70.e0) {
            x70.e0 e0Var = (x70.e0) hVarM0;
            try {
                long jK = x70.j.k(e0Var);
                Integer numValueOf = (-2147483648L > jK || jK > 2147483647L) ? null : Integer.valueOf((int) jK);
                if (numValueOf != null) {
                    return numValueOf.intValue();
                }
                C0(e0Var, "int", tag);
                throw new KotlinNothingValueException();
            } catch (IllegalArgumentException unused) {
                C0(e0Var, "int", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw w.e(-1, "Expected " + kotlin.jvm.internal.o0.c(x70.e0.class).u() + ", but had " + kotlin.jvm.internal.o0.c(hVarM0.getClass()).u() + " as the serialized body of int at element: " + B0(tag), hVarM0.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.y2
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public long W(String tag) {
        kotlin.jvm.internal.s.i(tag, "tag");
        x70.h hVarM0 = m0(tag);
        if (hVarM0 instanceof x70.e0) {
            x70.e0 e0Var = (x70.e0) hVarM0;
            try {
                return x70.j.k(e0Var);
            } catch (IllegalArgumentException unused) {
                C0(e0Var, Constants.LONG, tag);
                throw new KotlinNothingValueException();
            }
        }
        throw w.e(-1, "Expected " + kotlin.jvm.internal.o0.c(x70.e0.class).u() + ", but had " + kotlin.jvm.internal.o0.c(hVarM0.getClass()).u() + " as the serialized body of " + Constants.LONG + " at element: " + B0(tag), hVarM0.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.y2
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public short X(String tag) {
        kotlin.jvm.internal.s.i(tag, "tag");
        x70.h hVarM0 = m0(tag);
        if (hVarM0 instanceof x70.e0) {
            x70.e0 e0Var = (x70.e0) hVarM0;
            try {
                long jK = x70.j.k(e0Var);
                Short shValueOf = (-32768 > jK || jK > 32767) ? null : Short.valueOf((short) jK);
                if (shValueOf != null) {
                    return shValueOf.shortValue();
                }
                C0(e0Var, "short", tag);
                throw new KotlinNothingValueException();
            } catch (IllegalArgumentException unused) {
                C0(e0Var, "short", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw w.e(-1, "Expected " + kotlin.jvm.internal.o0.c(x70.e0.class).u() + ", but had " + kotlin.jvm.internal.o0.c(hVarM0.getClass()).u() + " as the serialized body of short at element: " + B0(tag), hVarM0.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.y2
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public String Y(String tag) {
        kotlin.jvm.internal.s.i(tag, "tag");
        x70.h hVarM0 = m0(tag);
        if (!(hVarM0 instanceof x70.e0)) {
            throw w.e(-1, "Expected " + kotlin.jvm.internal.o0.c(x70.e0.class).u() + ", but had " + kotlin.jvm.internal.o0.c(hVarM0.getClass()).u() + " as the serialized body of string at element: " + B0(tag), hVarM0.toString());
        }
        x70.e0 e0Var = (x70.e0) hVarM0;
        if (!(e0Var instanceof x70.u)) {
            throw w.e(-1, "Expected string value for a non-null key '" + tag + "', got null literal instead at element: " + B0(tag), n0().toString());
        }
        x70.u uVar = (x70.u) e0Var;
        if (uVar.getIsString() || getJson().getConfiguration().getIsLenient()) {
            return uVar.getContent();
        }
        throw w.e(-1, "String literal for key '" + tag + "' should be quoted at element: " + B0(tag) + ".\nUse 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.", n0().toString());
    }

    /* JADX INFO: renamed from: z0, reason: from getter */
    protected final String getPolymorphicDiscriminator() {
        return this.polymorphicDiscriminator;
    }

    private c(x70.b bVar, x70.h hVar, String str) {
        this.json = bVar;
        this.value = hVar;
        this.polymorphicDiscriminator = str;
        this.configuration = getJson().getConfiguration();
    }

    public /* synthetic */ c(x70.b bVar, x70.h hVar, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, hVar, (i11 & 4) != 0 ? null : str, null);
    }
}
