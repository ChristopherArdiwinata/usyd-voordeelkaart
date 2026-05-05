package fc;

import com.adyen.threeds2.R;
import java.io.File;
import kotlin.Metadata;
import lc.Options;
import wb.h0;
import wb.i0;

/* JADX INFO: compiled from: FileMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lfc/b;", "Lfc/c;", "Ljava/io/File;", "Lwb/h0;", "<init>", "()V", "data", "Llc/m;", "options", "b", "(Ljava/io/File;Llc/m;)Lwb/h0;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements c<File, h0> {
    @Override // fc.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h0 a(File data, Options options) {
        return i0.b("file", null, data.getPath(), null, null, null, 58, null);
    }
}
