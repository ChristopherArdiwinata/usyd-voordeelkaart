package p4;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: ContentDataType.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lp4/v;", "", "a", "Lp4/i;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface v {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f60864a;

    /* JADX INFO: renamed from: p4.v$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ContentDataType.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0014\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0005\u0010\b¨\u0006\u0015"}, d2 = {"Lp4/v$a;", "", "<init>", "()V", "Lp4/v;", "b", "Lp4/v;", "getNone", "()Lp4/v;", "None", "c", "a", "Text", "d", "getList", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.e.f21708d, "e", "getDate", "Date", "f", "Toggle", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f60864a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static final v None = w.a(0);

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private static final v Text = w.a(1);

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private static final v List = w.a(3);

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private static final v Date = w.a(4);

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private static final v Toggle = w.a(2);

        private Companion() {
        }

        public final v a() {
            return Text;
        }

        public final v b() {
            return Toggle;
        }
    }
}
