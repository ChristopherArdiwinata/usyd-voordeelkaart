package kotlin;

import com.adyen.threeds2.R;
import java.io.Closeable;
import kotlin.Metadata;

/* JADX INFO: renamed from: ix.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MapComposeViewRender.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001:\u0001\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lix/h;", "", "Landroidx/compose/ui/platform/a;", "view", "Lix/h$a;", "a", "(Landroidx/compose/ui/platform/a;)Lix/h$a;", "maps-compose_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface InterfaceC2286h {

    /* JADX INFO: renamed from: ix.h$a */
    /* JADX INFO: compiled from: MapComposeViewRender.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lix/h$a;", "Ljava/io/Closeable;", "Ll30/j0;", "d", "()V", "maps-compose_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface a extends Closeable {

        /* JADX INFO: renamed from: ix.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MapComposeViewRender.kt */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C0571a {
            public static void a(a aVar) {
                aVar.d();
            }
        }

        void d();
    }

    a a(androidx.compose.ui.platform.a view);
}
