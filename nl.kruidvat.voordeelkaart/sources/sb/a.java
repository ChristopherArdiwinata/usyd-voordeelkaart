package sb;

import com.adyen.threeds2.R;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlinx.datetime.Instant;
import p10.f;
import p10.i;
import p10.n;

/* JADX INFO: compiled from: InstantAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lsb/a;", "Lp10/f;", "Lkotlinx/datetime/Instant;", "<init>", "()V", "Lp10/i;", "reader", "i", "(Lp10/i;)Lkotlinx/datetime/Instant;", "Lp10/n;", "writer", "value", "Ll30/j0;", "j", "(Lp10/n;Lkotlinx/datetime/Instant;)V", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends f<Instant> {
    @Override // p10.f
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Instant b(i reader) throws IOException {
        s.i(reader, "reader");
        if (reader.d0() == i.b.NULL) {
            return (Instant) reader.S();
        }
        String timeRFC3339 = reader.a0();
        s.h(timeRFC3339, "timeRFC3339");
        return r70.a.toInstant(timeRFC3339);
    }

    @Override // p10.f
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void h(n writer, Instant value) throws IOException {
        s.i(writer, "writer");
        if (value == null) {
            writer.z();
        } else {
            writer.i0(value.toString());
        }
    }
}
