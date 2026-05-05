package ol;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: ComponentViewType.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\bg\u0018\u0000 \n2\u00020\u0001:\u0001\u0007R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lol/f;", "Lol/j;", "Lol/h;", "c", "()Lol/h;", "buttonViewProvider", "", "a", "()I", "buttonTextResId", "v0", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface f extends j {

    /* JADX INFO: renamed from: v0, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f58172a;

    /* JADX INFO: renamed from: ol.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ComponentViewType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lol/f$a;", "", "<init>", "()V", "", "b", "I", "a", "()I", "DEFAULT_BUTTON_TEXT_RES_ID", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f58172a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static final int DEFAULT_BUTTON_TEXT_RES_ID = kl.h.f44856j;

        private Companion() {
        }

        public final int a() {
            return DEFAULT_BUTTON_TEXT_RES_ID;
        }
    }

    /* JADX INFO: compiled from: ComponentViewType.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b {
        public static h a(f fVar) {
            return new o();
        }
    }

    int a();

    h c();
}
