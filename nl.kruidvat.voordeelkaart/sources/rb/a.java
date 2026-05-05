package rb;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlinx.datetime.Instant;
import p10.q;

/* JADX INFO: compiled from: MoshiProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lrb/a;", "", "<init>", "()V", "", "redactPii", "Lp10/q;", "a", "(Z)Lp10/q;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f65328a = new a();

    private a() {
    }

    public static /* synthetic */ q b(a aVar, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return aVar.a(z11);
    }

    public final q a(boolean redactPii) {
        q.b bVarA = new q.b().a(Instant.class, new sb.a());
        if (redactPii) {
            bVarA.a(ob.a.class, new sb.c());
        } else {
            bVarA.a(ob.a.class, new sb.b());
        }
        q qVarC = bVarA.c();
        s.h(qVarC, "builder.build()");
        return qVarC;
    }
}
