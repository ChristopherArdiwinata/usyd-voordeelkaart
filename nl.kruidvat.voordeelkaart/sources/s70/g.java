package s70;

import com.adyen.threeds2.R;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.o0;

/* JADX INFO: compiled from: PolymorphicSerializer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a9\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"", "T", "Lw70/b;", "Lv70/c;", "decoder", "", "klassName", "Ls70/a;", "a", "(Lw70/b;Lv70/c;Ljava/lang/String;)Ls70/a;", "Lv70/f;", "encoder", "value", "Ls70/i;", "b", "(Lw70/b;Lv70/f;Ljava/lang/Object;)Ls70/i;", "kotlinx-serialization-core"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {
    public static final <T> a<T> a(w70.b<T> bVar, v70.c decoder, String str) {
        kotlin.jvm.internal.s.i(bVar, "<this>");
        kotlin.jvm.internal.s.i(decoder, "decoder");
        a<T> aVarI = bVar.i(decoder, str);
        if (aVarI != null) {
            return aVarI;
        }
        w70.c.b(str, bVar.k());
        throw new KotlinNothingValueException();
    }

    public static final <T> i<T> b(w70.b<T> bVar, v70.f encoder, T value) {
        kotlin.jvm.internal.s.i(bVar, "<this>");
        kotlin.jvm.internal.s.i(encoder, "encoder");
        kotlin.jvm.internal.s.i(value, "value");
        i<T> iVarJ = bVar.j(encoder, value);
        if (iVarJ != null) {
            return iVarJ;
        }
        w70.c.a(o0.c(value.getClass()), bVar.k());
        throw new KotlinNothingValueException();
    }
}
