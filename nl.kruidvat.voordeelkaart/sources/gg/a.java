package gg;

import com.adyen.threeds2.R;
import ff.a;
import ff.j;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: DropInEvents.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00072\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lgg/a;", "", "<init>", "()V", "", "", "configData", "Lff/a$b;", "c", "(Ljava/util/Map;)Lff/a$b;", "message", "Lff/a$c;", "a", "(Ljava/lang/String;)Lff/a$c;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f32379a = new a();

    private a() {
    }

    public static /* synthetic */ a.Log b(a aVar, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        return aVar.a(str);
    }

    public final a.Log a(String message) {
        return new a.Log(null, 0L, false, "dropin", a.Log.EnumC0417a.CLOSED, null, null, null, message, 231, null);
    }

    public final a.Info c(Map<String, String> configData) {
        return j.h(j.f30326a, "dropin", null, null, configData, 6, null);
    }
}
