package androidx.compose.ui.platform;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: ViewRootForTest.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/platform/m3;", "Ln5/y1;", "t", "a", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface m3 extends n5.y1 {

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f4679a;

    /* JADX INFO: renamed from: androidx.compose.ui.platform.m3$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ViewRootForTest.android.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R6\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0007\u0010\b\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/platform/m3$a;", "", "<init>", "()V", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/m3;", "Ll30/j0;", "b", "Lz30/l;", "a", "()Lz30/l;", "setOnViewCreatedCallback", "(Lz30/l;)V", "getOnViewCreatedCallback$annotations", "onViewCreatedCallback", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f4679a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static z30.l<? super m3, l30.j0> onViewCreatedCallback;

        private Companion() {
        }

        public final z30.l<m3, l30.j0> a() {
            return onViewCreatedCallback;
        }
    }
}
