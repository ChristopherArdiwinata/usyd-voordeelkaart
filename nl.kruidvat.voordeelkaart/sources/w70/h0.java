package w70;

import com.adyen.threeds2.R;
import java.lang.Enum;
import java.util.Arrays;
import kotlin.Metadata;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: Enums.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010!\u001a\u00020\n8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0019\u0010 ¨\u0006\""}, d2 = {"Lw70/h0;", "", "T", "Ls70/b;", "", "serialName", "", "values", "<init>", "(Ljava/lang/String;[Ljava/lang/Enum;)V", "Lu70/f;", "h", "(Ljava/lang/String;)Lu70/f;", "Lv70/f;", "encoder", "value", "Ll30/j0;", "k", "(Lv70/f;Ljava/lang/Enum;)V", "Lv70/e;", "decoder", "j", "(Lv70/e;)Ljava/lang/Enum;", "toString", "()Ljava/lang/String;", "a", "[Ljava/lang/Enum;", "b", "Lu70/f;", "overriddenDescriptor", "c", "Ll30/m;", "()Lu70/f;", "descriptor", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h0<T extends Enum<T>> implements s70.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final T[] values;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private u70.f overriddenDescriptor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final l30.m descriptor;

    public h0(final String serialName, T[] values) {
        kotlin.jvm.internal.s.i(serialName, "serialName");
        kotlin.jvm.internal.s.i(values, "values");
        this.values = values;
        this.descriptor = l30.n.b(new z30.a() { // from class: w70.g0
            @Override // z30.a
            public final Object invoke() {
                return h0.i(this.f83312a, serialName);
            }
        });
    }

    private final u70.f h(String serialName) {
        f0 f0Var = new f0(serialName, this.values.length);
        for (T t11 : this.values) {
            f2.p(f0Var, t11.name(), false, 2, null);
        }
        return f0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u70.f i(h0 h0Var, String str) {
        u70.f fVar = h0Var.overriddenDescriptor;
        return fVar == null ? h0Var.h(str) : fVar;
    }

    @Override // s70.b, s70.i, s70.a
    /* JADX INFO: renamed from: a */
    public u70.f getDescriptor() {
        return (u70.f) this.descriptor.getValue();
    }

    @Override // s70.a
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public T d(v70.e decoder) {
        kotlin.jvm.internal.s.i(decoder, "decoder");
        int iM = decoder.m(getDescriptor());
        if (iM >= 0) {
            T[] tArr = this.values;
            if (iM < tArr.length) {
                return tArr[iM];
            }
        }
        throw new SerializationException(iM + " is not among valid " + getDescriptor().getSerialName() + " enum values, values size is " + this.values.length);
    }

    @Override // s70.i
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void e(v70.f encoder, T value) {
        kotlin.jvm.internal.s.i(encoder, "encoder");
        kotlin.jvm.internal.s.i(value, "value");
        int iY0 = kotlin.collections.n.y0(this.values, value);
        if (iY0 != -1) {
            encoder.k(getDescriptor(), iY0);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(value);
        sb2.append(" is not a valid enum ");
        sb2.append(getDescriptor().getSerialName());
        sb2.append(", must be one of ");
        String string = Arrays.toString(this.values);
        kotlin.jvm.internal.s.h(string, "toString(...)");
        sb2.append(string);
        throw new SerializationException(sb2.toString());
    }

    public String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().getSerialName() + '>';
    }
}
