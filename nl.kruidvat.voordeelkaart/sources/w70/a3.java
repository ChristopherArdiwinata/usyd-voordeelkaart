package w70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: Tuples.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00050\u0004B1\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ)\u0010\r\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ1\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u001a\u0010\"\u001a\u00020\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001a\u0010!¨\u0006#"}, d2 = {"Lw70/a3;", "A", "B", "C", "Ls70/b;", "Ll30/y;", "aSerializer", "bSerializer", "cSerializer", "<init>", "(Ls70/b;Ls70/b;Ls70/b;)V", "Lv70/c;", "composite", "h", "(Lv70/c;)Ll30/y;", "i", "Lv70/f;", "encoder", "value", "Ll30/j0;", "l", "(Lv70/f;Ll30/y;)V", "Lv70/e;", "decoder", "k", "(Lv70/e;)Ll30/y;", "a", "Ls70/b;", "b", "c", "Lu70/f;", "d", "Lu70/f;", "()Lu70/f;", "descriptor", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a3<A, B, C> implements s70.b<l30.y<? extends A, ? extends B, ? extends C>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final s70.b<A> aSerializer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final s70.b<B> bSerializer;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final s70.b<C> cSerializer;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final u70.f descriptor;

    public a3(s70.b<A> aSerializer, s70.b<B> bSerializer, s70.b<C> cSerializer) {
        kotlin.jvm.internal.s.i(aSerializer, "aSerializer");
        kotlin.jvm.internal.s.i(bSerializer, "bSerializer");
        kotlin.jvm.internal.s.i(cSerializer, "cSerializer");
        this.aSerializer = aSerializer;
        this.bSerializer = bSerializer;
        this.cSerializer = cSerializer;
        this.descriptor = u70.k.c("kotlin.Triple", new u70.f[0], new z30.l() { // from class: w70.z2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return a3.j(this.f83441a, (u70.a) obj);
            }
        });
    }

    private final l30.y<A, B, C> h(v70.c composite) {
        Object objB = v70.c.B(composite, getDescriptor(), 0, this.aSerializer, null, 8, null);
        Object objB2 = v70.c.B(composite, getDescriptor(), 1, this.bSerializer, null, 8, null);
        Object objB3 = v70.c.B(composite, getDescriptor(), 2, this.cSerializer, null, 8, null);
        composite.a(getDescriptor());
        return new l30.y<>(objB, objB2, objB3);
    }

    private final l30.y<A, B, C> i(v70.c composite) {
        Object objB = b3.f83267a;
        Object objB2 = b3.f83267a;
        Object objB3 = b3.f83267a;
        while (true) {
            int iC = composite.C(getDescriptor());
            if (iC == -1) {
                composite.a(getDescriptor());
                if (objB == b3.f83267a) {
                    throw new SerializationException("Element 'first' is missing");
                }
                if (objB2 == b3.f83267a) {
                    throw new SerializationException("Element 'second' is missing");
                }
                if (objB3 != b3.f83267a) {
                    return new l30.y<>(objB, objB2, objB3);
                }
                throw new SerializationException("Element 'third' is missing");
            }
            if (iC == 0) {
                objB = v70.c.B(composite, getDescriptor(), 0, this.aSerializer, null, 8, null);
            } else if (iC == 1) {
                objB2 = v70.c.B(composite, getDescriptor(), 1, this.bSerializer, null, 8, null);
            } else {
                if (iC != 2) {
                    throw new SerializationException("Unexpected index " + iC);
                }
                objB3 = v70.c.B(composite, getDescriptor(), 2, this.cSerializer, null, 8, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(a3 a3Var, u70.a buildClassSerialDescriptor) {
        kotlin.jvm.internal.s.i(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        u70.a.b(buildClassSerialDescriptor, "first", a3Var.aSerializer.getDescriptor(), null, false, 12, null);
        u70.a.b(buildClassSerialDescriptor, "second", a3Var.bSerializer.getDescriptor(), null, false, 12, null);
        u70.a.b(buildClassSerialDescriptor, "third", a3Var.cSerializer.getDescriptor(), null, false, 12, null);
        return l30.j0.f45804a;
    }

    @Override // s70.b, s70.i, s70.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public u70.f getDescriptor() {
        return this.descriptor;
    }

    @Override // s70.a
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public l30.y<A, B, C> d(v70.e decoder) {
        kotlin.jvm.internal.s.i(decoder, "decoder");
        v70.c cVarD = decoder.d(getDescriptor());
        return cVarD.k() ? h(cVarD) : i(cVarD);
    }

    @Override // s70.i
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void e(v70.f encoder, l30.y<? extends A, ? extends B, ? extends C> value) {
        kotlin.jvm.internal.s.i(encoder, "encoder");
        kotlin.jvm.internal.s.i(value, "value");
        v70.d dVarD = encoder.d(getDescriptor());
        dVarD.e(getDescriptor(), 0, this.aSerializer, value.d());
        dVarD.e(getDescriptor(), 1, this.bSerializer, value.e());
        dVarD.e(getDescriptor(), 2, this.cSerializer, value.f());
        dVarD.a(getDescriptor());
    }
}
