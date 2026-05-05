package ww;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.Serializer;
import com.adyen.threeds2.R;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import x70.b;

/* JADX INFO: compiled from: SessionData.kt */
/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\t\u0010\nJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0015"}, d2 = {"Lww/f0;", "Landroidx/datastore/core/Serializer;", "Lww/e0;", "Lww/n0;", "sessionGenerator", "<init>", "(Lww/n0;)V", "Ljava/io/InputStream;", "input", "readFrom", "(Ljava/io/InputStream;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "t", "Ljava/io/OutputStream;", "output", "Ll30/j0;", "b", "(Lww/e0;Ljava/io/OutputStream;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lww/n0;", "()Lww/e0;", "defaultValue", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f0 implements Serializer<SessionData> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final n0 sessionGenerator;

    @Inject
    public f0(n0 sessionGenerator) {
        kotlin.jvm.internal.s.i(sessionGenerator, "sessionGenerator");
        this.sessionGenerator = sessionGenerator;
    }

    @Override // androidx.datastore.core.Serializer
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SessionData getDefaultValue() {
        return new SessionData(this.sessionGenerator.a(null), (Time) null, (Map) null, 6, (DefaultConstructorMarker) null);
    }

    @Override // androidx.datastore.core.Serializer
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Object writeTo(SessionData sessionData, OutputStream outputStream, Continuation<? super l30.j0> continuation) throws IOException {
        outputStream.write(x60.r.E(x70.b.INSTANCE.b(SessionData.INSTANCE.serializer(), sessionData)));
        return l30.j0.f45804a;
    }

    @Override // androidx.datastore.core.Serializer
    public Object readFrom(InputStream inputStream, Continuation<? super SessionData> continuation) throws CorruptionException {
        try {
            b.Companion companion = x70.b.INSTANCE;
            String strB = x60.r.B(v30.a.c(inputStream));
            companion.getSerializersModule();
            return (SessionData) companion.a(SessionData.INSTANCE.serializer(), strB);
        } catch (Exception e11) {
            throw new CorruptionException("Cannot parse session data", e11);
        }
    }
}
