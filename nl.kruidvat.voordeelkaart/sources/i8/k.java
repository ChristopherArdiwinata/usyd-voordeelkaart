package i8;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.Serializer;
import androidx.glance.appwidget.protobuf.InvalidProtocolBufferException;
import com.adyen.threeds2.R;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;

/* JADX INFO: compiled from: LayoutProtoSerializer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ \u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Li8/k;", "Landroidx/datastore/core/Serializer;", "Li8/e;", "<init>", "()V", "Ljava/io/InputStream;", "input", "readFrom", "(Ljava/io/InputStream;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "t", "Ljava/io/OutputStream;", "output", "Ll30/j0;", "b", "(Li8/e;Ljava/io/OutputStream;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Li8/e;", "a", "()Li8/e;", "defaultValue", "glance-appwidget-proto"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k implements Serializer<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f37163a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final e defaultValue;

    static {
        e eVarS = e.S();
        s.h(eVarS, "getDefaultInstance()");
        defaultValue = eVarS;
    }

    private k() {
    }

    @Override // androidx.datastore.core.Serializer
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e getDefaultValue() {
        return defaultValue;
    }

    @Override // androidx.datastore.core.Serializer
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Object writeTo(e eVar, OutputStream outputStream, Continuation<? super j0> continuation) throws IOException {
        eVar.h(outputStream);
        return j0.f45804a;
    }

    @Override // androidx.datastore.core.Serializer
    public Object readFrom(InputStream inputStream, Continuation<? super e> continuation) throws IOException {
        try {
            e eVarV = e.V(inputStream);
            s.h(eVarV, "parseFrom(input)");
            return eVarV;
        } catch (InvalidProtocolBufferException e11) {
            throw new CorruptionException("Cannot read proto.", e11);
        }
    }
}
