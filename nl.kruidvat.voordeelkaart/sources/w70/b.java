package w70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: AbstractPolymorphicSerializer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\t\b\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00162\u0006\u0010\u0011\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00192\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u0000H\u0017¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lw70/b;", "", "T", "Ls70/b;", "<init>", "()V", "Lv70/c;", "compositeDecoder", "h", "(Lv70/c;)Ljava/lang/Object;", "Lv70/f;", "encoder", "value", "Ll30/j0;", "e", "(Lv70/f;Ljava/lang/Object;)V", "Lv70/e;", "decoder", "d", "(Lv70/e;)Ljava/lang/Object;", "", "klassName", "Ls70/a;", "i", "(Lv70/c;Ljava/lang/String;)Ls70/a;", "Ls70/i;", "j", "(Lv70/f;Ljava/lang/Object;)Ls70/i;", "Lg40/d;", "k", "()Lg40/d;", "baseClass", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class b<T> implements s70.b<T> {
    /* JADX INFO: Access modifiers changed from: private */
    public final T h(v70.c compositeDecoder) {
        return (T) v70.c.B(compositeDecoder, getDescriptor(), 1, s70.g.a(this, compositeDecoder, compositeDecoder.g(getDescriptor(), 0)), null, 8, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // s70.a
    public final T d(v70.e decoder) {
        T t11;
        kotlin.jvm.internal.s.i(decoder, "decoder");
        u70.f descriptor = getDescriptor();
        v70.c cVarD = decoder.d(descriptor);
        kotlin.jvm.internal.n0 n0Var = new kotlin.jvm.internal.n0();
        if (cVarD.k()) {
            t11 = (T) h(cVarD);
        } else {
            Object objB = null;
            while (true) {
                int iC = cVarD.C(getDescriptor());
                if (iC != -1) {
                    if (iC == 0) {
                        n0Var.f45123a = (T) cVarD.g(getDescriptor(), iC);
                    } else {
                        if (iC != 1) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Invalid index in polymorphic deserialization of ");
                            String str = (String) n0Var.f45123a;
                            if (str == null) {
                                str = "unknown class";
                            }
                            sb2.append(str);
                            sb2.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                            sb2.append(iC);
                            throw new SerializationException(sb2.toString());
                        }
                        T t12 = n0Var.f45123a;
                        if (t12 == 0) {
                            throw new IllegalArgumentException("Cannot read polymorphic value before its type token");
                        }
                        n0Var.f45123a = t12;
                        objB = v70.c.B(cVarD, getDescriptor(), iC, s70.g.a(this, cVarD, (String) t12), null, 8, null);
                    }
                } else {
                    if (objB == null) {
                        throw new IllegalArgumentException(("Polymorphic value has not been read for class " + ((String) n0Var.f45123a)).toString());
                    }
                    kotlin.jvm.internal.s.g(objB, "null cannot be cast to non-null type T of kotlinx.serialization.internal.AbstractPolymorphicSerializer");
                    t11 = (T) objB;
                }
            }
        }
        cVarD.a(descriptor);
        return t11;
    }

    @Override // s70.i
    public final void e(v70.f encoder, T value) {
        kotlin.jvm.internal.s.i(encoder, "encoder");
        kotlin.jvm.internal.s.i(value, "value");
        s70.i<? super T> iVarB = s70.g.b(this, encoder, value);
        u70.f descriptor = getDescriptor();
        v70.d dVarD = encoder.d(descriptor);
        dVarD.G(getDescriptor(), 0, iVarB.getDescriptor().getSerialName());
        u70.f descriptor2 = getDescriptor();
        kotlin.jvm.internal.s.g(iVarB, "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        dVarD.e(descriptor2, 1, iVarB, value);
        dVarD.a(descriptor);
    }

    public s70.a<T> i(v70.c decoder, String klassName) {
        kotlin.jvm.internal.s.i(decoder, "decoder");
        return decoder.getSerializersModule().d(k(), klassName);
    }

    public s70.i<T> j(v70.f encoder, T value) {
        kotlin.jvm.internal.s.i(encoder, "encoder");
        kotlin.jvm.internal.s.i(value, "value");
        return encoder.b().e(k(), value);
    }

    public abstract g40.d<T> k();
}
