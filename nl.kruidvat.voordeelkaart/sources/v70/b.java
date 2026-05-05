package v70;

import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import kotlin.Metadata;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import kotlinx.serialization.SerializationException;
import w70.o1;

/* JADX INFO: compiled from: AbstractEncoder.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u0010/\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b1\u00102J%\u00103\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b3\u00104J%\u00105\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0017¢\u0006\u0004\b5\u00106J%\u00107\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u001a¢\u0006\u0004\b7\u00108J%\u00109\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b9\u0010:J%\u0010;\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u001f¢\u0006\u0004\b;\u0010<J%\u0010=\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\"¢\u0006\u0004\b=\u0010>J%\u0010?\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020%¢\u0006\u0004\b?\u0010@J%\u0010A\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020(¢\u0006\u0004\bA\u0010BJ%\u0010C\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020+¢\u0006\u0004\bC\u0010DJ\u001d\u0010E\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\bE\u0010FJA\u0010J\u001a\u00020\t\"\n\b\u0000\u0010G*\u0004\u0018\u00010\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000H2\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0004\bJ\u0010KJA\u0010L\u001a\u00020\t\"\b\b\u0000\u0010G*\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000H2\b\u0010\u0012\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\bL\u0010K¨\u0006M"}, d2 = {"Lv70/b;", "Lv70/f;", "Lv70/d;", "<init>", "()V", "Lu70/f;", "descriptor", "d", "(Lu70/f;)Lv70/d;", "Ll30/j0;", "a", "(Lu70/f;)V", "", "index", "", i.f21753n, "(Lu70/f;I)Z", "", "value", "I", "(Ljava/lang/Object;)V", "v", "(Z)V", "", "i", "(B)V", "", "u", "(S)V", m20.a.f49006c, "(I)V", "", "o", "(J)V", "", "x", "(F)V", "", "h", "(D)V", "", "y", "(C)V", "", "F", "(Ljava/lang/String;)V", "enumDescriptor", "k", "(Lu70/f;I)V", "C", "(Lu70/f;)Lv70/f;", "s", "(Lu70/f;IZ)V", "n", "(Lu70/f;IB)V", "f", "(Lu70/f;IS)V", "q", "(Lu70/f;II)V", "A", "(Lu70/f;IJ)V", "w", "(Lu70/f;IF)V", "m", "(Lu70/f;ID)V", "B", "(Lu70/f;IC)V", "G", "(Lu70/f;ILjava/lang/String;)V", "p", "(Lu70/f;I)Lv70/f;", "T", "Ls70/i;", "serializer", "e", "(Lu70/f;ILs70/i;Ljava/lang/Object;)V", "g", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class b implements f, d {
    @Override // v70.d
    public final void A(u70.f descriptor, int index, long value) {
        s.i(descriptor, "descriptor");
        if (H(descriptor, index)) {
            o(value);
        }
    }

    @Override // v70.d
    public final void B(u70.f descriptor, int index, char value) {
        s.i(descriptor, "descriptor");
        if (H(descriptor, index)) {
            y(value);
        }
    }

    @Override // v70.f
    public f C(u70.f descriptor) {
        s.i(descriptor, "descriptor");
        return this;
    }

    @Override // v70.f
    public void D(int value) {
        I(Integer.valueOf(value));
    }

    @Override // v70.f
    public /* bridge */ d E(u70.f fVar, int i11) {
        return super.E(fVar, i11);
    }

    @Override // v70.f
    public void F(String value) {
        s.i(value, "value");
        I(value);
    }

    @Override // v70.d
    public final void G(u70.f descriptor, int index, String value) {
        s.i(descriptor, "descriptor");
        s.i(value, "value");
        if (H(descriptor, index)) {
            F(value);
        }
    }

    public boolean H(u70.f descriptor, int index) {
        s.i(descriptor, "descriptor");
        return true;
    }

    public void I(Object value) {
        s.i(value, "value");
        throw new SerializationException("Non-serializable " + o0.c(value.getClass()) + " is not supported by " + o0.c(getClass()) + " encoder");
    }

    @Override // v70.d
    public void a(u70.f descriptor) {
        s.i(descriptor, "descriptor");
    }

    @Override // v70.f
    public d d(u70.f descriptor) {
        s.i(descriptor, "descriptor");
        return this;
    }

    @Override // v70.d
    public <T> void e(u70.f descriptor, int index, s70.i<? super T> serializer, T value) {
        s.i(descriptor, "descriptor");
        s.i(serializer, "serializer");
        if (H(descriptor, index)) {
            l(serializer, value);
        }
    }

    @Override // v70.d
    public final void f(u70.f descriptor, int index, short value) {
        s.i(descriptor, "descriptor");
        if (H(descriptor, index)) {
            u(value);
        }
    }

    @Override // v70.d
    public <T> void g(u70.f descriptor, int index, s70.i<? super T> serializer, T value) {
        s.i(descriptor, "descriptor");
        s.i(serializer, "serializer");
        if (H(descriptor, index)) {
            j(serializer, value);
        }
    }

    @Override // v70.f
    public void h(double value) {
        I(Double.valueOf(value));
    }

    @Override // v70.f
    public void i(byte value) {
        I(Byte.valueOf(value));
    }

    @Override // v70.f
    public /* bridge */ <T> void j(s70.i<? super T> iVar, T t11) {
        super.j(iVar, t11);
    }

    @Override // v70.f
    public void k(u70.f enumDescriptor, int index) {
        s.i(enumDescriptor, "enumDescriptor");
        I(Integer.valueOf(index));
    }

    @Override // v70.f
    public /* bridge */ <T> void l(s70.i<? super T> iVar, T t11) {
        super.l(iVar, t11);
    }

    @Override // v70.d
    public final void m(u70.f descriptor, int index, double value) {
        s.i(descriptor, "descriptor");
        if (H(descriptor, index)) {
            h(value);
        }
    }

    @Override // v70.d
    public final void n(u70.f descriptor, int index, byte value) {
        s.i(descriptor, "descriptor");
        if (H(descriptor, index)) {
            i(value);
        }
    }

    @Override // v70.f
    public void o(long value) {
        I(Long.valueOf(value));
    }

    @Override // v70.d
    public final f p(u70.f descriptor, int index) {
        s.i(descriptor, "descriptor");
        return H(descriptor, index) ? C(descriptor.g(index)) : o1.f83367a;
    }

    @Override // v70.d
    public final void q(u70.f descriptor, int index, int value) {
        s.i(descriptor, "descriptor");
        if (H(descriptor, index)) {
            D(value);
        }
    }

    @Override // v70.d
    public /* bridge */ boolean r(u70.f fVar, int i11) {
        return super.r(fVar, i11);
    }

    @Override // v70.d
    public final void s(u70.f descriptor, int index, boolean value) {
        s.i(descriptor, "descriptor");
        if (H(descriptor, index)) {
            v(value);
        }
    }

    @Override // v70.f
    public void u(short value) {
        I(Short.valueOf(value));
    }

    @Override // v70.f
    public void v(boolean value) {
        I(Boolean.valueOf(value));
    }

    @Override // v70.d
    public final void w(u70.f descriptor, int index, float value) {
        s.i(descriptor, "descriptor");
        if (H(descriptor, index)) {
            x(value);
        }
    }

    @Override // v70.f
    public void x(float value) {
        I(Float.valueOf(value));
    }

    @Override // v70.f
    public void y(char value) {
        I(Character.valueOf(value));
    }

    @Override // v70.f
    public /* bridge */ void z() {
        super.z();
    }
}
