package ww;

import android.util.Log;
import com.adyen.threeds2.R;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;

/* JADX INFO: compiled from: EventGDTLogger.kt */
/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00112\u00020\u0001:\u0001\u000eB\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, d2 = {"Lww/g;", "Lww/h;", "Lyv/b;", "Lnp/j;", "transportFactoryProvider", "<init>", "(Lyv/b;)V", "Lww/i0;", "value", "", "c", "(Lww/i0;)[B", "sessionEvent", "Ll30/j0;", "a", "(Lww/i0;)V", "Lyv/b;", "b", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final yv.b<np.j> transportFactoryProvider;

    @Inject
    public g(yv.b<np.j> transportFactoryProvider) {
        kotlin.jvm.internal.s.i(transportFactoryProvider, "transportFactoryProvider");
        this.transportFactoryProvider = transportFactoryProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] c(SessionEvent value) {
        String strB = j0.f84797a.c().b(value);
        kotlin.jvm.internal.s.h(strB, "encode(...)");
        Log.d("FirebaseSessions", "Session Event Type: " + value.getEventType().name());
        byte[] bytes = strB.getBytes(x60.d.UTF_8);
        kotlin.jvm.internal.s.h(bytes, "getBytes(...)");
        return bytes;
    }

    @Override // ww.h
    public void a(SessionEvent sessionEvent) {
        kotlin.jvm.internal.s.i(sessionEvent, "sessionEvent");
        this.transportFactoryProvider.get().a("FIREBASE_APPQUALITY_SESSION", SessionEvent.class, np.c.b("json"), new np.h() { // from class: ww.f
            @Override // np.h
            public final Object apply(Object obj) {
                return this.f84783a.c((SessionEvent) obj);
            }
        }).a(np.d.f(sessionEvent));
    }
}
