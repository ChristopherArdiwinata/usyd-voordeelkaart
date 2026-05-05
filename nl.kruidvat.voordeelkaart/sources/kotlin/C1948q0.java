package kotlin;

import android.content.Context;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.DataStoreFactory;
import com.adyen.threeds2.R;
import i8.e;
import i8.k;
import java.io.File;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.u;
import p8.c;

/* JADX INFO: renamed from: f8.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: WidgetLayout.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lf8/q0;", "Lp8/c;", "Li8/e;", "<init>", "()V", "Landroid/content/Context;", "context", "", "fileKey", "Ljava/io/File;", "b", "(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;", "Landroidx/datastore/core/DataStore;", "a", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C1948q0 implements c<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1948q0 f27875a = new C1948q0();

    /* JADX INFO: renamed from: f8.q0$a */
    /* JADX INFO: compiled from: WidgetLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ljava/io/File;", "a", "()Ljava/io/File;"}, k = 3, mv = {1, 8, 0})
    static final class a extends u implements z30.a<File> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f27876b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f27877c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, String str) {
            super(0);
            this.f27876b = context;
            this.f27877c = str;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final File invoke() {
            return w7.a.a(this.f27876b, this.f27877c);
        }
    }

    private C1948q0() {
    }

    @Override // p8.c
    public Object a(Context context, String str, Continuation<? super DataStore<e>> continuation) {
        return DataStoreFactory.create$default(DataStoreFactory.INSTANCE, k.f37163a, null, null, null, new a(context, str), 14, null);
    }

    @Override // p8.c
    public File b(Context context, String fileKey) {
        return w7.a.a(context, fileKey);
    }
}
