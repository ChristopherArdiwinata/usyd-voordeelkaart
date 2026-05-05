package h70;

import com.adyen.threeds2.R;
import f70.g3;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import k70.b0;
import k70.c0;
import k70.d0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.u0;
import kotlinx.coroutines.channels.ClosedReceiveChannelException;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.internal.UndeliveredElementException;
import l30.j0;
import l30.u;

/* JADX INFO: compiled from: BufferedChannel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0003:\u0086\u0001B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\"\b\u0002\u0010\b\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b\f\u0010\rJ6\u0010\u0013\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0016\u001a\u00020\u0006*\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJG\u0010 \u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!JG\u0010\"\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010!J\u0017\u0010$\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u0011H\u0003¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u0011H\u0002¢\u0006\u0004\b'\u0010%J\u001b\u0010(\u001a\u00020\u001e*\u00020\u001c2\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b(\u0010)J.\u0010+\u001a\u00028\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b+\u0010,J)\u0010-\u001a\u00020\u0006*\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b-\u0010\u0017J\u001d\u0010.\u001a\u00020\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0002¢\u0006\u0004\b.\u0010/J4\u00101\u001a\b\u0012\u0004\u0012\u00028\u0000002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b1\u0010,J#\u00102\u001a\u00020\u00062\u0012\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u0000000\u0018H\u0002¢\u0006\u0004\b2\u0010/J9\u00103\u001a\u0004\u0018\u00010\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b3\u00104J9\u00105\u001a\u0004\u0018\u00010\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b5\u00104J)\u00106\u001a\u00020\u001e*\u00020\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0006H\u0002¢\u0006\u0004\b8\u00109J-\u0010;\u001a\u00020\u001e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\u0011H\u0002¢\u0006\u0004\b;\u0010<J-\u0010=\u001a\u00020\u001e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\u0011H\u0002¢\u0006\u0004\b=\u0010<J\u0019\u0010?\u001a\u00020\u00062\b\b\u0002\u0010>\u001a\u00020\u0011H\u0002¢\u0006\u0004\b?\u0010@J%\u0010D\u001a\u00020\u00062\n\u0010B\u001a\u0006\u0012\u0002\b\u00030A2\b\u0010C\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\bD\u0010EJ\u001b\u0010F\u001a\u00020\u00062\n\u0010B\u001a\u0006\u0012\u0002\b\u00030AH\u0002¢\u0006\u0004\bF\u0010GJ%\u0010I\u001a\u0004\u0018\u00010\u001c2\b\u0010C\u001a\u0004\u0018\u00010\u001c2\b\u0010H\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0006H\u0002¢\u0006\u0004\bK\u00109J\u000f\u0010L\u001a\u00020\u0006H\u0002¢\u0006\u0004\bL\u00109J\u000f\u0010M\u001a\u00020\u0006H\u0002¢\u0006\u0004\bM\u00109J\u000f\u0010N\u001a\u00020\u0006H\u0002¢\u0006\u0004\bN\u00109J\u000f\u0010O\u001a\u00020\u0006H\u0002¢\u0006\u0004\bO\u00109J\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010P\u001a\u00020\u0011H\u0002¢\u0006\u0004\bQ\u0010RJ\u0017\u0010S\u001a\u00020\u00062\u0006\u0010P\u001a\u00020\u0011H\u0002¢\u0006\u0004\bS\u0010@J\u0015\u0010T\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bT\u0010UJ\u001d\u0010W\u001a\u00020\u00112\f\u0010V\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bW\u0010XJ\u001d\u0010Y\u001a\u00020\u00062\f\u0010V\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bY\u0010ZJ%\u0010\\\u001a\u00020\u00062\f\u0010V\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010[\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\\\u0010]J\u0013\u0010^\u001a\u00020\u0006*\u00020\u0015H\u0002¢\u0006\u0004\b^\u0010_J\u0013\u0010`\u001a\u00020\u0006*\u00020\u0015H\u0002¢\u0006\u0004\b`\u0010_J\u001b\u0010b\u001a\u00020\u0006*\u00020\u00152\u0006\u0010a\u001a\u00020\u001eH\u0002¢\u0006\u0004\bb\u0010cJ\u001f\u0010f\u001a\u00020\u001e2\u0006\u0010d\u001a\u00020\u00112\u0006\u0010e\u001a\u00020\u001eH\u0002¢\u0006\u0004\bf\u0010gJ-\u0010i\u001a\u00020\u001e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010h\u001a\u00020\u0011H\u0002¢\u0006\u0004\bi\u0010<J-\u0010l\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0006\u0010j\u001a\u00020\u00112\f\u0010k\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bl\u0010mJ-\u0010n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0006\u0010j\u001a\u00020\u00112\f\u0010k\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bn\u0010mJ5\u0010p\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0006\u0010j\u001a\u00020\u00112\f\u0010k\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010o\u001a\u00020\u0011H\u0002¢\u0006\u0004\bp\u0010qJ%\u0010r\u001a\u00020\u00062\u0006\u0010j\u001a\u00020\u00112\f\u0010k\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\br\u0010sJ\u0017\u0010u\u001a\u00020\u00062\u0006\u0010t\u001a\u00020\u0011H\u0002¢\u0006\u0004\bu\u0010@J\u0017\u0010v\u001a\u00020\u00062\u0006\u0010t\u001a\u00020\u0011H\u0002¢\u0006\u0004\bv\u0010@JG\u0010z\u001a \u0012\u0004\u0012\u00020x\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u000000\u0012\u0004\u0012\u00020y\u0012\u0004\u0012\u00020\u00060w*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u0007H\u0002¢\u0006\u0004\bz\u0010{J-\u0010~\u001a\u00020\u00062\u0006\u0010|\u001a\u00020x2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u0000002\u0006\u0010}\u001a\u00020yH\u0002¢\u0006\u0004\b~\u0010\u007fJO\u0010\u0081\u0001\u001a\u001d\u0012\u0004\u0012\u00020x\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020y\u0012\u0004\u0012\u00020\u00060\u0080\u0001*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u00072\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001JC\u0010\u0083\u0001\u001a\u001a\u0012\u0004\u0012\u00020x\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020y\u0012\u0004\u0012\u00020\u00060w*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u0007H\u0002¢\u0006\u0005\b\u0083\u0001\u0010{J)\u0010\u0084\u0001\u001a\u00020\u00062\u0006\u0010|\u001a\u00020x2\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010}\u001a\u00020yH\u0002¢\u0006\u0005\b\u0084\u0001\u0010\u007fJ\u001a\u0010\u0085\u0001\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u0000H\u0096@¢\u0006\u0005\b\u0085\u0001\u0010\rJ \u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\u0006002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J \u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020\u0006002\u0006\u0010\u000b\u001a\u00028\u0000H\u0004¢\u0006\u0006\b\u0088\u0001\u0010\u0087\u0001J\u0011\u0010\u0089\u0001\u001a\u00020\u0006H\u0014¢\u0006\u0005\b\u0089\u0001\u00109J\u0011\u0010\u008a\u0001\u001a\u00020\u0006H\u0014¢\u0006\u0005\b\u008a\u0001\u00109J\u0013\u0010\u008b\u0001\u001a\u00028\u0000H\u0096@¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u0019\u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u00028\u000000H\u0096@¢\u0006\u0006\b\u008d\u0001\u0010\u008c\u0001J\u0018\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00028\u000000H\u0016¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u001a\u0010\u0091\u0001\u001a\u00020\u00062\u0007\u0010\u0090\u0001\u001a\u00020\u0011H\u0004¢\u0006\u0005\b\u0091\u0001\u0010@J\u0019\u0010\u0092\u0001\u001a\u00020\u00062\u0006\u0010h\u001a\u00020\u0011H\u0000¢\u0006\u0005\b\u0092\u0001\u0010@J\u001a\u0010\u0094\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0093\u0001H\u0096\u0002¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u0011\u0010\u0096\u0001\u001a\u00020\u0006H\u0014¢\u0006\u0005\b\u0096\u0001\u00109J\u001c\u0010\u0097\u0001\u001a\u00020\u001e2\b\u0010|\u001a\u0004\u0018\u00010xH\u0016¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\"\u0010\u009b\u0001\u001a\u00020\u00062\u0010\u0010|\u001a\f\u0018\u00010\u0099\u0001j\u0005\u0018\u0001`\u009a\u0001¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u001c\u0010\u009d\u0001\u001a\u00020\u001e2\b\u0010|\u001a\u0004\u0018\u00010xH\u0010¢\u0006\u0006\b\u009d\u0001\u0010\u0098\u0001J%\u0010\u009f\u0001\u001a\u00020\u001e2\b\u0010|\u001a\u0004\u0018\u00010x2\u0007\u0010\u009e\u0001\u001a\u00020\u001eH\u0014¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J)\u0010¢\u0001\u001a\u00020\u00062\u0015\u0010¡\u0001\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010x\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u0012\u0010¤\u0001\u001a\u00020\u001eH\u0000¢\u0006\u0006\b¤\u0001\u0010¥\u0001J\u0013\u0010§\u0001\u001a\u00030¦\u0001H\u0016¢\u0006\u0006\b§\u0001\u0010¨\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010©\u0001R/\u0010\b\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u00078\u0000X\u0081\u0004¢\u0006\u0007\n\u0005\b:\u0010ª\u0001Rc\u0010®\u0001\u001aG\u0012\b\u0012\u0006\u0012\u0002\b\u00030A\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020x\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020y\u0012\u0004\u0012\u00020\u00060\u0080\u0001\u0018\u00010\u0080\u0001j\u0005\u0018\u0001`«\u00018\u0002X\u0082\u0004¢\u0006\u000f\n\u0006\b\u008e\u0001\u0010¬\u0001\u0012\u0005\b\u00ad\u0001\u00109R\u0017\u0010±\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\b\u001a\u0006\b¯\u0001\u0010°\u0001R\u0017\u0010³\u0001\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\b\u001a\u0006\b²\u0001\u0010¥\u0001R\u0017\u0010¶\u0001\u001a\u00020x8BX\u0082\u0004¢\u0006\b\u001a\u0006\b´\u0001\u0010µ\u0001R\u001a\u0010¸\u0001\u001a\u00020\u001e*\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b·\u0001\u0010%R\u001a\u0010º\u0001\u001a\u00020\u001e*\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¹\u0001\u0010%R\u0016\u0010[\u001a\u00020\u00118@X\u0080\u0004¢\u0006\b\u001a\u0006\b»\u0001\u0010°\u0001R\u0017\u0010½\u0001\u001a\u00020\u00118@X\u0080\u0004¢\u0006\b\u001a\u0006\b¼\u0001\u0010°\u0001R*\u0010Á\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u0000000¾\u00018VX\u0096\u0004¢\u0006\u000e\u0012\u0005\bÀ\u0001\u00109\u001a\u0005\b:\u0010¿\u0001R\u0019\u0010Ã\u0001\u001a\u0004\u0018\u00010x8DX\u0084\u0004¢\u0006\b\u001a\u0006\bÂ\u0001\u0010µ\u0001R\u0017\u0010Å\u0001\u001a\u00020x8DX\u0084\u0004¢\u0006\b\u001a\u0006\bÄ\u0001\u0010µ\u0001R\u0017\u0010Ç\u0001\u001a\u00020\u001e8TX\u0094\u0004¢\u0006\b\u001a\u0006\bÆ\u0001\u0010¥\u0001R\u001e\u0010Ê\u0001\u001a\u00020\u001e8VX\u0097\u0004¢\u0006\u000f\u0012\u0005\bÉ\u0001\u00109\u001a\u0006\bÈ\u0001\u0010¥\u0001R\u001d\u0010e\u001a\u00020\u001e8VX\u0097\u0004¢\u0006\u000f\u0012\u0005\bÌ\u0001\u00109\u001a\u0006\bË\u0001\u0010¥\u0001R\r\u0010Î\u0001\u001a\u00030Í\u00018\u0002X\u0082\u0004R\r\u0010Ï\u0001\u001a\u00030Í\u00018\u0002X\u0082\u0004R\r\u0010Ð\u0001\u001a\u00030Í\u00018\u0002X\u0082\u0004R\r\u0010Ñ\u0001\u001a\u00030Í\u00018\u0002X\u0082\u0004R\u0019\u0010Ó\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0Ò\u00018\u0002X\u0082\u0004R\u0019\u0010Ô\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0Ò\u00018\u0002X\u0082\u0004R\u0019\u0010Õ\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0Ò\u00018\u0002X\u0082\u0004R\u0015\u0010Ö\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0Ò\u00018\u0002X\u0082\u0004R\u0015\u0010×\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0Ò\u00018\u0002X\u0082\u0004¨\u0006Ø\u0001"}, d2 = {"Lh70/e;", "E", "Lh70/g;", "", "capacity", "Lkotlin/Function1;", "Ll30/j0;", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "onUndeliveredElement", "<init>", "(ILz30/l;)V", "element", "O0", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lh70/m;", "segment", "index", "", "s", "h1", "(Lh70/m;ILjava/lang/Object;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lf70/g3;", "V0", "(Lf70/g3;Lh70/m;I)V", "Lf70/n;", "cont", "P0", "(Ljava/lang/Object;Lf70/n;)V", "", "waiter", "", "closed", "q1", "(Lh70/m;ILjava/lang/Object;JLjava/lang/Object;Z)I", "r1", "curSendersAndCloseStatus", "i1", "(J)Z", "curSenders", "O", "j1", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "r", "a1", "(Lh70/m;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "U0", "M0", "(Lf70/n;)V", "Lh70/k;", "Z0", "L0", "o1", "(Lh70/m;IJLjava/lang/Object;)Ljava/lang/Object;", "p1", "k1", "(Ljava/lang/Object;Lh70/m;I)Z", "X", "()V", "b", "m1", "(Lh70/m;IJ)Z", "n1", "nAttempts", "s0", "(J)V", "Ln70/k;", "select", "ignoredParam", "b1", "(Ln70/k;Ljava/lang/Object;)V", "N0", "(Ln70/k;)V", "selectResult", "W0", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "u0", "G0", "F0", "E0", "V", "sendersCur", "U", "(J)Lh70/m;", "T", "R", "()Lh70/m;", "lastSegment", "C0", "(Lh70/m;)J", "c1", "(Lh70/m;)V", "sendersCounter", "Q", "(Lh70/m;J)V", "d1", "(Lf70/g3;)V", "e1", "receiver", "f1", "(Lf70/g3;Z)V", "sendersAndCloseStatusCur", "isClosedForReceive", "w0", "(JZ)Z", "globalIndex", "v0", "id", "startFrom", "a0", "(JLh70/m;)Lh70/m;", "Z", "currentBufferEndCounter", "Y", "(JLh70/m;J)Lh70/m;", "H0", "(JLh70/m;)V", "value", "t1", "s1", "Lkotlin/reflect/KFunction3;", "", "Lp30/h;", "N", "(Lz30/l;)Lg40/g;", "cause", "context", "I0", "(Ljava/lang/Throwable;Ljava/lang/Object;Lp30/h;)V", "Lkotlin/Function3;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(Lz30/l;Ljava/lang/Object;)Lz30/q;", "K", "J0", "j", "a", "(Ljava/lang/Object;)Ljava/lang/Object;", "l1", "R0", "Q0", "h", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "c", "()Ljava/lang/Object;", "globalCellIndex", "W", "u1", "Lh70/i;", "iterator", "()Lh70/i;", "K0", "i", "(Ljava/lang/Throwable;)Z", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "k", "(Ljava/util/concurrent/CancellationException;)V", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "cancel", m20.a.f49005b, "(Ljava/lang/Throwable;Z)Z", "handler", "l", "(Lz30/l;)V", "r0", "()Z", "", "toString", "()Ljava/lang/String;", "I", "Lz30/l;", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "Lz30/q;", "getOnUndeliveredElementReceiveCancellationConstructor$annotations", "onUndeliveredElementReceiveCancellationConstructor", "c0", "()J", "bufferEndCounter", "B0", "isRendezvousOrUnlimited", "i0", "()Ljava/lang/Throwable;", "receiveException", "z0", "isClosedForSend0", "y0", "isClosedForReceive0", "p0", "l0", "receiversCounter", "Ln70/g;", "()Ln70/g;", "getOnReceiveCatching$annotations", "onReceiveCatching", "f0", "closeCause", "m0", "sendException", "A0", "isConflatedDropOldest", "m", "isClosedForSend$annotations", "isClosedForSend", "x0", "isClosedForReceive$annotations", "Lkotlinx/atomicfu/AtomicLong;", "sendersAndCloseStatus", "receivers", "bufferEnd", "completedExpandBuffersAndPauseFlag", "Lkotlinx/atomicfu/AtomicRef;", "sendSegment", "receiveSegment", "bufferEndSegment", "_closeCause", "closeHandler", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class e<E> implements h70.g<E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f34667d = AtomicLongFieldUpdater.newUpdater(e.class, "sendersAndCloseStatus$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f34668e = AtomicLongFieldUpdater.newUpdater(e.class, "receivers$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f34669f = AtomicLongFieldUpdater.newUpdater(e.class, "bufferEnd$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f34670g = AtomicLongFieldUpdater.newUpdater(e.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f34671h = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "sendSegment$volatile");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f34672i = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "receiveSegment$volatile");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f34673j = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "bufferEndSegment$volatile");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f34674k = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_closeCause$volatile");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f34675l = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int capacity;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final z30.l<E, j0> onUndeliveredElement;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final z30.q<n70.k<?>, Object, Object, z30.q<Throwable, Object, p30.h, j0>> onUndeliveredElementReceiveCancellationConstructor;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\u000e\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005H\u0096B¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0016\u001a\u00020\u00102\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u00152\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00028\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0010¢\u0006\u0004\b\u001d\u0010\u0012R\u0018\u0010 \u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001fR\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lh70/e$a;", "Lh70/i;", "Lf70/g3;", "<init>", "(Lh70/e;)V", "", "g", "()Z", "Lh70/m;", "segment", "", "index", "", "r", "f", "(Lh70/m;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll30/j0;", "h", "()V", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lk70/b0;", "d", "(Lk70/b0;I)V", "next", "()Ljava/lang/Object;", "element", "i", "(Ljava/lang/Object;)Z", "j", "", "Ljava/lang/Object;", "receiveResult", "Lf70/p;", "b", "Lf70/p;", "continuation", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class a implements i<E>, g3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private Object receiveResult = h70.f.f34709p;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private f70.p<? super Boolean> continuation;

        public a() {
        }

        private final Object f(m<E> mVar, int i11, long j11, Continuation<? super Boolean> continuation) throws Throwable {
            Boolean boolA;
            z30.l<E, j0> lVar;
            m mVarZ;
            e<E> eVar = e.this;
            f70.p pVarB = f70.r.b(q30.b.c(continuation));
            try {
                this.continuation = pVarB;
                try {
                    Object objO1 = eVar.o1(mVar, i11, j11, this);
                    if (objO1 == h70.f.f34706m) {
                        eVar.U0(this, mVar, i11);
                    } else {
                        z30.q qVarL = null;
                        if (objO1 == h70.f.f34708o) {
                            if (j11 < eVar.p0()) {
                                mVar.b();
                            }
                            m mVar2 = (m) e.j0().get(eVar);
                            while (true) {
                                if (eVar.x0()) {
                                    h();
                                    break;
                                }
                                long andIncrement = e.k0().getAndIncrement(eVar);
                                int i12 = h70.f.f34695b;
                                long j12 = andIncrement / ((long) i12);
                                int i13 = (int) (andIncrement % ((long) i12));
                                if (mVar2.id != j12) {
                                    mVarZ = eVar.Z(j12, mVar2);
                                    if (mVarZ == null) {
                                    }
                                } else {
                                    mVarZ = mVar2;
                                }
                                objO1 = eVar.o1(mVarZ, i13, andIncrement, this);
                                if (objO1 == h70.f.f34706m) {
                                    eVar.U0(this, mVarZ, i13);
                                    break;
                                }
                                if (objO1 == h70.f.f34708o) {
                                    if (andIncrement < eVar.p0()) {
                                        mVarZ.b();
                                    }
                                    mVar2 = mVarZ;
                                } else {
                                    if (objO1 == h70.f.f34707n) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    mVarZ.b();
                                    this.receiveResult = objO1;
                                    this.continuation = null;
                                    boolA = kotlin.coroutines.jvm.internal.b.a(true);
                                    lVar = eVar.onUndeliveredElement;
                                    if (lVar != null) {
                                    }
                                }
                            }
                            pVarB.M(boolA, qVarL);
                        } else {
                            mVar.b();
                            this.receiveResult = objO1;
                            this.continuation = null;
                            boolA = kotlin.coroutines.jvm.internal.b.a(true);
                            lVar = eVar.onUndeliveredElement;
                            if (lVar != null) {
                                qVarL = eVar.L(lVar, objO1);
                            }
                            pVarB.M(boolA, qVarL);
                        }
                    }
                    Object objU = pVarB.u();
                    if (objU == q30.b.f()) {
                        kotlin.coroutines.jvm.internal.h.c(continuation);
                    }
                    return objU;
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    pVarB.O();
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }

        private final boolean g() throws Throwable {
            this.receiveResult = h70.f.z();
            Throwable thF0 = e.this.f0();
            if (thF0 == null) {
                return false;
            }
            throw d0.a(thF0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void h() {
            f70.p<? super Boolean> pVar = this.continuation;
            kotlin.jvm.internal.s.f(pVar);
            this.continuation = null;
            this.receiveResult = h70.f.z();
            Throwable thF0 = e.this.f0();
            if (thF0 == null) {
                u.Companion companion = l30.u.INSTANCE;
                pVar.resumeWith(l30.u.b(Boolean.FALSE));
            } else {
                u.Companion companion2 = l30.u.INSTANCE;
                pVar.resumeWith(l30.u.b(l30.v.a(thF0)));
            }
        }

        @Override // h70.i
        public Object a(Continuation<? super Boolean> continuation) throws Throwable {
            m<E> mVarZ;
            boolean zG = true;
            if (this.receiveResult == h70.f.f34709p || this.receiveResult == h70.f.z()) {
                e<E> eVar = e.this;
                m<E> mVar = (m) e.j0().get(eVar);
                while (!eVar.x0()) {
                    long andIncrement = e.k0().getAndIncrement(eVar);
                    int i11 = h70.f.f34695b;
                    long j11 = andIncrement / ((long) i11);
                    int i12 = (int) (andIncrement % ((long) i11));
                    if (mVar.id != j11) {
                        mVarZ = eVar.Z(j11, mVar);
                        if (mVarZ == null) {
                            continue;
                        }
                    } else {
                        mVarZ = mVar;
                    }
                    Object objO1 = eVar.o1(mVarZ, i12, andIncrement, null);
                    if (objO1 == h70.f.f34706m) {
                        throw new IllegalStateException("unreachable");
                    }
                    if (objO1 == h70.f.f34708o) {
                        if (andIncrement < eVar.p0()) {
                            mVarZ.b();
                        }
                        mVar = mVarZ;
                    } else {
                        if (objO1 == h70.f.f34707n) {
                            return f(mVarZ, i12, andIncrement, continuation);
                        }
                        mVarZ.b();
                        this.receiveResult = objO1;
                    }
                }
                zG = g();
            }
            return kotlin.coroutines.jvm.internal.b.a(zG);
        }

        @Override // f70.g3
        public void d(b0<?> segment, int index) {
            f70.p<? super Boolean> pVar = this.continuation;
            if (pVar != null) {
                pVar.d(segment, index);
            }
        }

        public final boolean i(E element) {
            f70.p<? super Boolean> pVar = this.continuation;
            kotlin.jvm.internal.s.f(pVar);
            this.continuation = null;
            this.receiveResult = element;
            Boolean bool = Boolean.TRUE;
            e<E> eVar = e.this;
            z30.l<E, j0> lVar = eVar.onUndeliveredElement;
            return h70.f.B(pVar, bool, lVar != null ? eVar.L(lVar, element) : null);
        }

        public final void j() {
            f70.p<? super Boolean> pVar = this.continuation;
            kotlin.jvm.internal.s.f(pVar);
            this.continuation = null;
            this.receiveResult = h70.f.z();
            Throwable thF0 = e.this.f0();
            if (thF0 == null) {
                u.Companion companion = l30.u.INSTANCE;
                pVar.resumeWith(l30.u.b(Boolean.FALSE));
            } else {
                u.Companion companion2 = l30.u.INSTANCE;
                pVar.resumeWith(l30.u.b(l30.v.a(thF0)));
            }
        }

        @Override // h70.i
        public E next() throws Throwable {
            E e11 = (E) this.receiveResult;
            if (e11 == h70.f.f34709p) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.receiveResult = h70.f.f34709p;
            if (e11 != h70.f.z()) {
                return e11;
            }
            throw d0.a(e.this.i0());
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lh70/e$b;", "Lf70/g3;", "Lf70/n;", "", "cont", "Lf70/n;", "a", "()Lf70/n;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class b implements g3 {
        public final f70.n<Boolean> a() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class c extends kotlin.jvm.internal.p implements z30.q<Throwable, E, p30.h, j0> {
        c(Object obj) {
            super(3, obj, e.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ j0 invoke(Throwable th2, Object obj, p30.h hVar) {
            m(th2, obj, hVar);
            return j0.f45804a;
        }

        public final void m(Throwable th2, E e11, p30.h hVar) {
            ((e) this.receiver).J0(th2, e11, hVar);
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class d extends kotlin.jvm.internal.p implements z30.q<Throwable, k<? extends E>, p30.h, j0> {
        d(Object obj) {
            super(3, obj, e.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ j0 invoke(Throwable th2, Object obj, p30.h hVar) {
            m(th2, ((k) obj).getHolder(), hVar);
            return j0.f45804a;
        }

        public final void m(Throwable th2, Object obj, p30.h hVar) {
            ((e) this.receiver).I0(th2, obj, hVar);
        }
    }

    /* JADX INFO: renamed from: h70.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class C0484e extends kotlin.jvm.internal.p implements z30.q<e<?>, n70.k<?>, Object, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0484e f34682b = new C0484e();

        C0484e() {
            super(3, e.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ j0 invoke(e<?> eVar, n70.k<?> kVar, Object obj) {
            m(eVar, kVar, obj);
            return j0.f45804a;
        }

        public final void m(e<?> eVar, n70.k<?> kVar, Object obj) {
            eVar.b1(kVar, obj);
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class f extends kotlin.jvm.internal.p implements z30.q<e<?>, Object, Object, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f34683b = new f();

        f() {
            super(3, e.class, "processResultSelectReceiveCatching", "processResultSelectReceiveCatching(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        @Override // z30.q
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(e<?> eVar, Object obj, Object obj2) {
            return eVar.W0(obj, obj2);
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.channels.BufferedChannel", f = "BufferedChannel.kt", l = {759}, m = "receiveCatching-JP2dKIU$suspendImpl")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g<E> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f34684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e<E> f34685b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f34686c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(e<E> eVar, Continuation<? super g> continuation) {
            super(continuation);
            this.f34685b = eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.f34684a = obj;
            this.f34686c |= Integer.MIN_VALUE;
            Object objY0 = e.Y0(this.f34685b, this);
            return objY0 == q30.b.f() ? objY0 : k.b(objY0);
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.channels.BufferedChannel", f = "BufferedChannel.kt", l = {3117}, m = "receiveCatchingOnNoWaiterSuspend-GKJJFZk")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f34687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f34688b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f34689c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f34690d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f34691e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ e<E> f34692f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f34693g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(e<E> eVar, Continuation<? super h> continuation) {
            super(continuation);
            this.f34692f = eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.f34691e = obj;
            this.f34693g |= Integer.MIN_VALUE;
            Object objZ0 = this.f34692f.Z0(null, 0, 0L, this);
            return objZ0 == q30.b.f() ? objZ0 : k.b(objZ0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(int i11, z30.l<? super E, j0> lVar) {
        this.capacity = i11;
        this.onUndeliveredElement = lVar;
        if (i11 < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i11 + ", should be >=0").toString());
        }
        this.bufferEnd$volatile = h70.f.A(i11);
        this.completedExpandBuffersAndPauseFlag$volatile = c0();
        m mVar = new m(0L, null, this, 3);
        this.sendSegment$volatile = mVar;
        this.receiveSegment$volatile = mVar;
        if (B0()) {
            mVar = h70.f.f34694a;
            kotlin.jvm.internal.s.g(mVar, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = mVar;
        this.onUndeliveredElementReceiveCancellationConstructor = lVar != 0 ? new z30.q() { // from class: h70.b
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return e.S0(this.f34661a, (n70.k) obj, obj2, obj3);
            }
        } : null;
        this._closeCause$volatile = h70.f.f34712s;
    }

    private final boolean B0() {
        long jC0 = c0();
        return jC0 == 0 || jC0 == Long.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
    
        r8 = (h70.m) r8.h();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final long C0(h70.m<E> r8) {
        /*
            r7 = this;
        L0:
            int r0 = h70.f.f34695b
            int r0 = r0 + (-1)
        L4:
            r1 = -1
            r3 = -1
            if (r3 >= r0) goto L3c
            long r3 = r8.id
            int r5 = h70.f.f34695b
            long r5 = (long) r5
            long r3 = r3 * r5
            long r5 = (long) r0
            long r3 = r3 + r5
            long r5 = r7.l0()
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 >= 0) goto L1a
            return r1
        L1a:
            java.lang.Object r1 = r8.B(r0)
            if (r1 == 0) goto L2c
            k70.e0 r2 = h70.f.k()
            if (r1 != r2) goto L27
            goto L2c
        L27:
            k70.e0 r2 = h70.f.f34697d
            if (r1 != r2) goto L39
            return r3
        L2c:
            k70.e0 r2 = h70.f.z()
            boolean r1 = r8.v(r0, r1, r2)
            if (r1 == 0) goto L1a
            r8.t()
        L39:
            int r0 = r0 + (-1)
            goto L4
        L3c:
            k70.c r8 = r8.h()
            h70.m r8 = (h70.m) r8
            if (r8 != 0) goto L0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: h70.e.C0(h70.m):long");
    }

    private final void E0() {
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f34667d;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            if (((int) (j11 >> 60)) != 0) {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j11, h70.f.w(1152921504606846975L & j11, 1)));
    }

    private final void F0() {
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f34667d;
        do {
            j11 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j11, h70.f.w(1152921504606846975L & j11, 3)));
    }

    private final void G0() {
        long j11;
        long jW;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f34667d;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            int i11 = (int) (j11 >> 60);
            if (i11 == 0) {
                jW = h70.f.w(1152921504606846975L & j11, 2);
            } else if (i11 != 1) {
                return;
            } else {
                jW = h70.f.w(1152921504606846975L & j11, 3);
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j11, jW));
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0011, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void H0(long r5, h70.m<E> r7) {
        /*
            r4 = this;
        L0:
            long r0 = r7.id
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L11
            k70.c r0 = r7.f()
            h70.m r0 = (h70.m) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r7 = r0
            goto L0
        L11:
            boolean r5 = r7.k()
            if (r5 == 0) goto L22
            k70.c r5 = r7.f()
            h70.m r5 = (h70.m) r5
            if (r5 != 0) goto L20
            goto L22
        L20:
            r7 = r5
            goto L11
        L22:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = e0()
        L26:
            java.lang.Object r6 = r5.get(r4)
            k70.b0 r6 = (k70.b0) r6
            long r0 = r6.id
            long r2 = r7.id
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L35
            return
        L35:
            boolean r0 = r7.u()
            if (r0 != 0) goto L3c
            goto L11
        L3c:
            boolean r0 = androidx.concurrent.futures.b.a(r5, r4, r6, r7)
            if (r0 == 0) goto L4c
            boolean r5 = r6.p()
            if (r5 == 0) goto L4b
            r6.n()
        L4b:
            return
        L4c:
            boolean r6 = r7.p()
            if (r6 == 0) goto L26
            r7.n()
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: h70.e.H0(long, h70.m):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I0(Throwable cause, Object element, p30.h context) {
        z30.l<E, j0> lVar = this.onUndeliveredElement;
        kotlin.jvm.internal.s.f(lVar);
        Object objF = k.f(element);
        kotlin.jvm.internal.s.f(objF);
        k70.x.a(lVar, objF, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J0(Throwable cause, E element, p30.h context) {
        z30.l<E, j0> lVar = this.onUndeliveredElement;
        kotlin.jvm.internal.s.f(lVar);
        k70.x.a(lVar, element, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final g40.g<j0> K(z30.l<? super E, j0> lVar) {
        return new c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final z30.q<Throwable, Object, p30.h, j0> L(final z30.l<? super E, j0> lVar, final E e11) {
        return new z30.q() { // from class: h70.c
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return e.M(lVar, e11, (Throwable) obj, obj2, (p30.h) obj3);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L0(f70.n<? super k<? extends E>> cont) {
        u.Companion companion = l30.u.INSTANCE;
        cont.resumeWith(l30.u.b(k.b(k.INSTANCE.a(f0()))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 M(z30.l lVar, Object obj, Throwable th2, Object obj2, p30.h hVar) {
        k70.x.a(lVar, obj, hVar);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M0(f70.n<? super E> cont) {
        u.Companion companion = l30.u.INSTANCE;
        cont.resumeWith(l30.u.b(l30.v.a(i0())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final g40.g<j0> N(z30.l<? super E, j0> lVar) {
        return new d(this);
    }

    private final void N0(n70.k<?> select) {
        select.e(h70.f.z());
    }

    private final boolean O(long curSenders) {
        return curSenders < c0() || curSenders < l0() + ((long) this.capacity);
    }

    private final Object O0(E e11, Continuation<? super j0> continuation) {
        UndeliveredElementException undeliveredElementExceptionC;
        f70.p pVar = new f70.p(q30.b.c(continuation), 1);
        pVar.B();
        z30.l<E, j0> lVar = this.onUndeliveredElement;
        if (lVar == null || (undeliveredElementExceptionC = k70.x.c(lVar, e11, null, 2, null)) == null) {
            Throwable thM0 = m0();
            u.Companion companion = l30.u.INSTANCE;
            pVar.resumeWith(l30.u.b(l30.v.a(thM0)));
        } else {
            l30.g.a(undeliveredElementExceptionC, m0());
            u.Companion companion2 = l30.u.INSTANCE;
            pVar.resumeWith(l30.u.b(l30.v.a(undeliveredElementExceptionC)));
        }
        Object objU = pVar.u();
        if (objU == q30.b.f()) {
            kotlin.coroutines.jvm.internal.h.c(continuation);
        }
        return objU == q30.b.f() ? objU : j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P0(E element, f70.n<? super j0> cont) {
        z30.l<E, j0> lVar = this.onUndeliveredElement;
        if (lVar != null) {
            k70.x.a(lVar, element, cont.getContext());
        }
        Throwable thM0 = m0();
        u.Companion companion = l30.u.INSTANCE;
        cont.resumeWith(l30.u.b(l30.v.a(thM0)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Q(m<E> lastSegment, long sendersCounter) {
        Object objB = k70.j.b(null, 1, null);
        loop0: while (lastSegment != null) {
            for (int i11 = h70.f.f34695b - 1; -1 < i11; i11--) {
                if ((lastSegment.id * ((long) h70.f.f34695b)) + ((long) i11) < sendersCounter) {
                    break loop0;
                }
                while (true) {
                    Object objB2 = lastSegment.B(i11);
                    if (objB2 != null && objB2 != h70.f.f34698e) {
                        if (!(objB2 instanceof WaiterEB)) {
                            if (!(objB2 instanceof g3)) {
                                break;
                            }
                            if (lastSegment.v(i11, objB2, h70.f.z())) {
                                objB = k70.j.c(objB, objB2);
                                lastSegment.C(i11, true);
                                break;
                            }
                        } else {
                            if (lastSegment.v(i11, objB2, h70.f.z())) {
                                objB = k70.j.c(objB, ((WaiterEB) objB2).waiter);
                                lastSegment.C(i11, true);
                                break;
                            }
                        }
                    } else {
                        if (lastSegment.v(i11, objB2, h70.f.z())) {
                            lastSegment.t();
                            break;
                        }
                    }
                }
            }
            lastSegment = (m) lastSegment.h();
        }
        if (objB != null) {
            if (!(objB instanceof ArrayList)) {
                d1((g3) objB);
                return;
            }
            kotlin.jvm.internal.s.g(objB, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
            ArrayList arrayList = (ArrayList) objB;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                d1((g3) arrayList.get(size));
            }
        }
    }

    private final m<E> R() {
        Object obj = f34673j.get(this);
        m mVar = (m) f34671h.get(this);
        if (mVar.id > ((m) obj).id) {
            obj = mVar;
        }
        m mVar2 = (m) f34672i.get(this);
        if (mVar2.id > ((m) obj).id) {
            obj = mVar2;
        }
        return (m) k70.b.b((k70.c) obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z30.q S0(final e eVar, final n70.k kVar, Object obj, final Object obj2) {
        return new z30.q() { // from class: h70.d
            @Override // z30.q
            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                return e.T0(obj2, eVar, kVar, (Throwable) obj3, obj4, (p30.h) obj5);
            }
        };
    }

    private final void T(long sendersCur) {
        c1(U(sendersCur));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 T0(Object obj, e eVar, n70.k kVar, Throwable th2, Object obj2, p30.h hVar) {
        if (obj != h70.f.z()) {
            k70.x.a(eVar.onUndeliveredElement, obj, kVar.getContext());
        }
        return j0.f45804a;
    }

    private final m<E> U(long sendersCur) {
        m<E> mVarR = R();
        if (A0()) {
            long jC0 = C0(mVarR);
            if (jC0 != -1) {
                W(jC0);
            }
        }
        Q(mVarR, sendersCur);
        return mVarR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U0(g3 g3Var, m<E> mVar, int i11) {
        R0();
        g3Var.d(mVar, i11);
    }

    private final void V() {
        m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V0(g3 g3Var, m<E> mVar, int i11) {
        g3Var.d(mVar, i11 + h70.f.f34695b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object W0(Object ignoredParam, Object selectResult) {
        return k.b(selectResult == h70.f.z() ? k.INSTANCE.a(f0()) : k.INSTANCE.c(selectResult));
    }

    private final void X() {
        if (B0()) {
            return;
        }
        m<E> mVar = (m) f34673j.get(this);
        while (true) {
            long andIncrement = f34669f.getAndIncrement(this);
            int i11 = h70.f.f34695b;
            long j11 = andIncrement / ((long) i11);
            if (p0() <= andIncrement) {
                if (mVar.id < j11 && mVar.f() != 0) {
                    H0(j11, mVar);
                }
                t0(this, 0L, 1, null);
                return;
            }
            if (mVar.id != j11) {
                m<E> mVarY = Y(j11, mVar, andIncrement);
                if (mVarY == null) {
                    continue;
                } else {
                    mVar = mVarY;
                }
            }
            if (m1(mVar, (int) (andIncrement % ((long) i11)), andIncrement)) {
                t0(this, 0L, 1, null);
                return;
            }
            t0(this, 0L, 1, null);
        }
    }

    static /* synthetic */ <E> Object X0(e<E> eVar, Continuation<? super E> continuation) throws Throwable {
        m<E> mVar;
        m<E> mVar2 = (m) j0().get(eVar);
        while (!eVar.x0()) {
            long andIncrement = k0().getAndIncrement(eVar);
            int i11 = h70.f.f34695b;
            long j11 = andIncrement / ((long) i11);
            int i12 = (int) (andIncrement % ((long) i11));
            if (mVar2.id != j11) {
                m<E> mVarZ = eVar.Z(j11, mVar2);
                if (mVarZ == null) {
                    continue;
                } else {
                    mVar = mVarZ;
                }
            } else {
                mVar = mVar2;
            }
            e<E> eVar2 = eVar;
            Object objO1 = eVar2.o1(mVar, i12, andIncrement, null);
            if (objO1 == h70.f.f34706m) {
                throw new IllegalStateException("unexpected");
            }
            if (objO1 != h70.f.f34708o) {
                if (objO1 == h70.f.f34707n) {
                    return eVar2.a1(mVar, i12, andIncrement, continuation);
                }
                mVar.b();
                return objO1;
            }
            if (andIncrement < eVar2.p0()) {
                mVar.b();
            }
            eVar = eVar2;
            mVar2 = mVar;
        }
        throw d0.a(eVar.i0());
    }

    private final m<E> Y(long id2, m<E> startFrom, long currentBufferEndCounter) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f34673j;
        z30.p pVar = (z30.p) h70.f.y();
        loop0: while (true) {
            objC = k70.b.c(startFrom, id2, pVar);
            if (!c0.c(objC)) {
                b0 b0VarB = c0.b(objC);
                while (true) {
                    b0 b0Var = (b0) atomicReferenceFieldUpdater.get(this);
                    if (b0Var.id >= b0VarB.id) {
                        break loop0;
                    }
                    if (!b0VarB.u()) {
                        break;
                    }
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, b0Var, b0VarB)) {
                        if (b0Var.p()) {
                            b0Var.n();
                        }
                    } else if (b0VarB.p()) {
                        b0VarB.n();
                    }
                }
            } else {
                break;
            }
        }
        if (c0.c(objC)) {
            V();
            H0(id2, startFrom);
            t0(this, 0L, 1, null);
            return null;
        }
        m<E> mVar = (m) c0.b(objC);
        if (mVar.id <= id2) {
            return mVar;
        }
        long j11 = mVar.id;
        int i11 = h70.f.f34695b;
        if (f34669f.compareAndSet(this, currentBufferEndCounter + 1, j11 * ((long) i11))) {
            s0((mVar.id * ((long) i11)) - currentBufferEndCounter);
        } else {
            t0(this, 0L, 1, null);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ <E> java.lang.Object Y0(h70.e<E> r13, kotlin.coroutines.Continuation<? super h70.k<? extends E>> r14) throws java.lang.Throwable {
        /*
            boolean r0 = r14 instanceof h70.e.g
            if (r0 == 0) goto L14
            r0 = r14
            h70.e$g r0 = (h70.e.g) r0
            int r1 = r0.f34686c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f34686c = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            h70.e$g r0 = new h70.e$g
            r0.<init>(r13, r14)
            goto L12
        L1a:
            java.lang.Object r14 = r6.f34684a
            java.lang.Object r0 = q30.b.f()
            int r1 = r6.f34686c
            r2 = 1
            if (r1 == 0) goto L39
            if (r1 != r2) goto L31
            l30.v.b(r14)
            h70.k r14 = (h70.k) r14
            java.lang.Object r13 = r14.getHolder()
            return r13
        L31:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L39:
            l30.v.b(r14)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r14 = t()
            java.lang.Object r14 = r14.get(r13)
            h70.m r14 = (h70.m) r14
        L46:
            boolean r1 = r13.x0()
            if (r1 == 0) goto L57
            h70.k$b r14 = h70.k.INSTANCE
            java.lang.Throwable r13 = r13.f0()
            java.lang.Object r13 = r14.a(r13)
            return r13
        L57:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = u()
            long r4 = r1.getAndIncrement(r13)
            int r1 = h70.f.f34695b
            long r7 = (long) r1
            long r7 = r4 / r7
            long r9 = (long) r1
            long r9 = r4 % r9
            int r3 = (int) r9
            long r9 = r14.id
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r1 == 0) goto L77
            h70.m r1 = q(r13, r7, r14)
            if (r1 != 0) goto L75
            goto L46
        L75:
            r8 = r1
            goto L78
        L77:
            r8 = r14
        L78:
            r12 = 0
            r7 = r13
            r9 = r3
            r10 = r4
            java.lang.Object r13 = I(r7, r8, r9, r10, r12)
            r1 = r7
            k70.e0 r14 = h70.f.r()
            if (r13 == r14) goto Lb6
            k70.e0 r14 = h70.f.h()
            if (r13 != r14) goto L9b
            long r13 = r1.p0()
            int r13 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r13 >= 0) goto L98
            r8.b()
        L98:
            r13 = r1
            r14 = r8
            goto L46
        L9b:
            k70.e0 r14 = h70.f.s()
            if (r13 != r14) goto Lac
            r6.f34686c = r2
            r2 = r8
            java.lang.Object r13 = r1.Z0(r2, r3, r4, r6)
            if (r13 != r0) goto Lab
            return r0
        Lab:
            return r13
        Lac:
            r8.b()
            h70.k$b r14 = h70.k.INSTANCE
            java.lang.Object r13 = r14.c(r13)
            return r13
        Lb6:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "unexpected"
            r13.<init>(r14)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: h70.e.Y0(h70.e, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m<E> Z(long id2, m<E> startFrom) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f34672i;
        z30.p pVar = (z30.p) h70.f.y();
        loop0: while (true) {
            objC = k70.b.c(startFrom, id2, pVar);
            if (!c0.c(objC)) {
                b0 b0VarB = c0.b(objC);
                while (true) {
                    b0 b0Var = (b0) atomicReferenceFieldUpdater.get(this);
                    if (b0Var.id >= b0VarB.id) {
                        break loop0;
                    }
                    if (!b0VarB.u()) {
                        break;
                    }
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, b0Var, b0VarB)) {
                        if (b0Var.p()) {
                            b0Var.n();
                        }
                    } else if (b0VarB.p()) {
                        b0VarB.n();
                    }
                }
            } else {
                break;
            }
        }
        if (c0.c(objC)) {
            V();
            if (startFrom.id * ((long) h70.f.f34695b) < p0()) {
                startFrom.b();
            }
            return null;
        }
        m<E> mVar = (m) c0.b(objC);
        if (!B0() && id2 <= c0() / ((long) h70.f.f34695b)) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f34673j;
            while (true) {
                b0 b0Var2 = (b0) atomicReferenceFieldUpdater2.get(this);
                if (b0Var2.id >= mVar.id || !mVar.u()) {
                    break;
                }
                if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater2, this, b0Var2, mVar)) {
                    if (b0Var2.p()) {
                        b0Var2.n();
                    }
                } else if (mVar.p()) {
                    mVar.n();
                }
            }
        }
        long j11 = mVar.id;
        if (j11 <= id2) {
            return mVar;
        }
        int i11 = h70.f.f34695b;
        s1(j11 * ((long) i11));
        if (mVar.id * ((long) i11) < p0()) {
            mVar.b();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Z0(h70.m<E> r11, int r12, long r13, kotlin.coroutines.Continuation<? super h70.k<? extends E>> r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h70.e.Z0(h70.m, int, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m<E> a0(long id2, m<E> startFrom) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f34671h;
        z30.p pVar = (z30.p) h70.f.y();
        loop0: while (true) {
            objC = k70.b.c(startFrom, id2, pVar);
            if (!c0.c(objC)) {
                b0 b0VarB = c0.b(objC);
                while (true) {
                    b0 b0Var = (b0) atomicReferenceFieldUpdater.get(this);
                    if (b0Var.id >= b0VarB.id) {
                        break loop0;
                    }
                    if (!b0VarB.u()) {
                        break;
                    }
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, b0Var, b0VarB)) {
                        if (b0Var.p()) {
                            b0Var.n();
                        }
                    } else if (b0VarB.p()) {
                        b0VarB.n();
                    }
                }
            } else {
                break;
            }
        }
        if (c0.c(objC)) {
            V();
            if (startFrom.id * ((long) h70.f.f34695b) < l0()) {
                startFrom.b();
            }
            return null;
        }
        m<E> mVar = (m) c0.b(objC);
        long j11 = mVar.id;
        if (j11 <= id2) {
            return mVar;
        }
        int i11 = h70.f.f34695b;
        t1(j11 * ((long) i11));
        if (mVar.id * ((long) i11) < l0()) {
            mVar.b();
        }
        return null;
    }

    private final Object a1(m<E> mVar, int i11, long j11, Continuation<? super E> continuation) {
        m mVar2;
        f70.p pVarB = f70.r.b(q30.b.c(continuation));
        try {
            Object objO1 = o1(mVar, i11, j11, pVarB);
            if (objO1 == h70.f.f34706m) {
                U0(pVarB, mVar, i11);
            } else {
                g40.g gVarK = null;
                gVarK = null;
                if (objO1 == h70.f.f34708o) {
                    if (j11 < p0()) {
                        mVar.b();
                    }
                    m mVar3 = (m) j0().get(this);
                    while (true) {
                        if (x0()) {
                            M0(pVarB);
                            break;
                        }
                        long andIncrement = k0().getAndIncrement(this);
                        int i12 = h70.f.f34695b;
                        long j12 = andIncrement / ((long) i12);
                        int i13 = (int) (andIncrement % ((long) i12));
                        if (mVar3.id != j12) {
                            m mVarZ = Z(j12, mVar3);
                            if (mVarZ != null) {
                                mVar2 = mVarZ;
                            }
                        } else {
                            mVar2 = mVar3;
                        }
                        objO1 = o1(mVar2, i13, andIncrement, pVarB);
                        m mVar4 = mVar2;
                        if (objO1 == h70.f.f34706m) {
                            f70.p pVar = pVarB != null ? pVarB : null;
                            if (pVar != null) {
                                U0(pVar, mVar4, i13);
                            }
                        } else if (objO1 == h70.f.f34708o) {
                            if (andIncrement < p0()) {
                                mVar4.b();
                            }
                            mVar3 = mVar4;
                        } else {
                            if (objO1 == h70.f.f34707n) {
                                throw new IllegalStateException("unexpected");
                            }
                            mVar4.b();
                            z30.l<E, j0> lVar = this.onUndeliveredElement;
                            if (lVar != null) {
                                gVarK = K(lVar);
                            }
                        }
                    }
                } else {
                    mVar.b();
                    z30.l<E, j0> lVar2 = this.onUndeliveredElement;
                    if (lVar2 != null) {
                        gVarK = K(lVar2);
                    }
                }
                pVarB.M(objO1, (z30.q) gVarK);
            }
            Object objU = pVarB.u();
            if (objU == q30.b.f()) {
                kotlin.coroutines.jvm.internal.h.c(continuation);
            }
            return objU;
        } catch (Throwable th2) {
            pVarB.O();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b1(n70.k<?> select, Object ignoredParam) {
        m mVar;
        m mVar2 = (m) j0().get(this);
        while (!x0()) {
            long andIncrement = k0().getAndIncrement(this);
            int i11 = h70.f.f34695b;
            long j11 = andIncrement / ((long) i11);
            int i12 = (int) (andIncrement % ((long) i11));
            if (mVar2.id != j11) {
                m mVarZ = Z(j11, mVar2);
                if (mVarZ == null) {
                    continue;
                } else {
                    mVar = mVarZ;
                }
            } else {
                mVar = mVar2;
            }
            n70.k<?> kVar = select;
            Object objO1 = o1(mVar, i12, andIncrement, kVar);
            mVar2 = mVar;
            if (objO1 == h70.f.f34706m) {
                g3 g3Var = kVar instanceof g3 ? (g3) kVar : null;
                if (g3Var != null) {
                    U0(g3Var, mVar2, i12);
                    return;
                }
                return;
            }
            if (objO1 != h70.f.f34708o) {
                if (objO1 == h70.f.f34707n) {
                    throw new IllegalStateException("unexpected");
                }
                mVar2.b();
                kVar.e(objO1);
                return;
            }
            if (andIncrement < p0()) {
                mVar2.b();
            }
            select = kVar;
        }
        N0(select);
    }

    private final long c0() {
        return f34669f.get(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b3, code lost:
    
        r12 = (h70.m) r12.h();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void c1(h70.m<E> r12) {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h70.e.c1(h70.m):void");
    }

    private final void d1(g3 g3Var) {
        f1(g3Var, true);
    }

    private final void e1(g3 g3Var) {
        f1(g3Var, false);
    }

    private final void f1(g3 g3Var, boolean z11) {
        if (g3Var instanceof b) {
            f70.n<Boolean> nVarA = ((b) g3Var).a();
            u.Companion companion = l30.u.INSTANCE;
            nVarA.resumeWith(l30.u.b(Boolean.FALSE));
            return;
        }
        if (g3Var instanceof f70.n) {
            Continuation continuation = (Continuation) g3Var;
            u.Companion companion2 = l30.u.INSTANCE;
            continuation.resumeWith(l30.u.b(l30.v.a(z11 ? i0() : m0())));
        } else if (g3Var instanceof v) {
            f70.p<k<? extends E>> pVar = ((v) g3Var).cont;
            u.Companion companion3 = l30.u.INSTANCE;
            pVar.resumeWith(l30.u.b(k.b(k.INSTANCE.a(f0()))));
        } else if (g3Var instanceof a) {
            ((a) g3Var).j();
        } else {
            if (g3Var instanceof n70.k) {
                ((n70.k) g3Var).f(this, h70.f.z());
                return;
            }
            throw new IllegalStateException(("Unexpected waiter: " + g3Var).toString());
        }
    }

    static /* synthetic */ <E> Object g1(e<E> eVar, E e11, Continuation<? super j0> continuation) {
        m<E> mVar;
        m<E> mVar2 = (m) n0().get(eVar);
        while (true) {
            long andIncrement = o0().getAndIncrement(eVar);
            long j11 = andIncrement & 1152921504606846975L;
            boolean zZ0 = eVar.z0(andIncrement);
            int i11 = h70.f.f34695b;
            long j12 = j11 / ((long) i11);
            int i12 = (int) (j11 % ((long) i11));
            if (mVar2.id != j12) {
                m<E> mVarA0 = eVar.a0(j12, mVar2);
                if (mVarA0 != null) {
                    mVar = mVarA0;
                } else if (zZ0) {
                    Object objO0 = eVar.O0(e11, continuation);
                    if (objO0 == q30.b.f()) {
                        return objO0;
                    }
                }
            } else {
                mVar = mVar2;
            }
            e<E> eVar2 = eVar;
            E e12 = e11;
            int iQ1 = eVar2.q1(mVar, i12, e12, j11, null, zZ0);
            if (iQ1 == 0) {
                mVar.b();
                break;
            }
            if (iQ1 == 1) {
                break;
            }
            if (iQ1 != 2) {
                if (iQ1 == 3) {
                    Object objH1 = eVar2.h1(mVar, i12, e12, j11, continuation);
                    if (objH1 == q30.b.f()) {
                        return objH1;
                    }
                } else if (iQ1 != 4) {
                    if (iQ1 == 5) {
                        mVar.b();
                    }
                    eVar = eVar2;
                    mVar2 = mVar;
                    e11 = e12;
                } else {
                    if (j11 < eVar2.l0()) {
                        mVar.b();
                    }
                    Object objO02 = eVar2.O0(e12, continuation);
                    if (objO02 == q30.b.f()) {
                        return objO02;
                    }
                }
            } else if (zZ0) {
                mVar.t();
                Object objO03 = eVar2.O0(e12, continuation);
                if (objO03 == q30.b.f()) {
                    return objO03;
                }
            }
        }
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00fd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object h1(h70.m<E> r17, int r18, E r19, long r20, kotlin.coroutines.Continuation<? super l30.j0> r22) {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h70.e.h1(h70.m, int, java.lang.Object, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Throwable i0() {
        Throwable thF0 = f0();
        return thF0 == null ? new ClosedReceiveChannelException("Channel was closed") : thF0;
    }

    private final boolean i1(long curSendersAndCloseStatus) {
        if (z0(curSendersAndCloseStatus)) {
            return false;
        }
        return !O(curSendersAndCloseStatus & 1152921504606846975L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater j0() {
        return f34672i;
    }

    private final boolean j1(Object obj, E e11) {
        if (obj instanceof n70.k) {
            return ((n70.k) obj).f(this, e11);
        }
        if (obj instanceof v) {
            kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            f70.p<k<? extends E>> pVar = ((v) obj).cont;
            k kVarB = k.b(k.INSTANCE.c(e11));
            z30.l<E, j0> lVar = this.onUndeliveredElement;
            return h70.f.B(pVar, kVarB, (z30.q) (lVar != null ? N(lVar) : null));
        }
        if (obj instanceof a) {
            kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((a) obj).i(e11);
        }
        if (obj instanceof f70.n) {
            kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            f70.n nVar = (f70.n) obj;
            z30.l<E, j0> lVar2 = this.onUndeliveredElement;
            return h70.f.B(nVar, e11, (z30.q) (lVar2 != null ? K(lVar2) : null));
        }
        throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater k0() {
        return f34668e;
    }

    private final boolean k1(Object obj, m<E> mVar, int i11) {
        if (obj instanceof f70.n) {
            kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return h70.f.C((f70.n) obj, j0.f45804a, null, 2, null);
        }
        if (obj instanceof n70.k) {
            kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            n70.m mVarX = ((n70.j) obj).x(this, j0.f45804a);
            if (mVarX == n70.m.REREGISTER) {
                mVar.w(i11);
            }
            return mVarX == n70.m.SUCCESSFUL;
        }
        if (obj instanceof b) {
            return h70.f.C(((b) obj).a(), Boolean.TRUE, null, 2, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    private final boolean m1(m<E> segment, int index, long b11) {
        Object objB = segment.B(index);
        if (!(objB instanceof g3) || b11 < f34668e.get(this) || !segment.v(index, objB, h70.f.f34700g)) {
            return n1(segment, index, b11);
        }
        if (k1(objB, segment, index)) {
            segment.F(index, h70.f.f34697d);
            return true;
        }
        segment.F(index, h70.f.f34703j);
        segment.C(index, false);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater n0() {
        return f34671h;
    }

    private final boolean n1(m<E> segment, int index, long b11) {
        while (true) {
            Object objB = segment.B(index);
            if (objB instanceof g3) {
                if (b11 < f34668e.get(this)) {
                    if (segment.v(index, objB, new WaiterEB((g3) objB))) {
                        return true;
                    }
                } else if (segment.v(index, objB, h70.f.f34700g)) {
                    if (k1(objB, segment, index)) {
                        segment.F(index, h70.f.f34697d);
                        return true;
                    }
                    segment.F(index, h70.f.f34703j);
                    segment.C(index, false);
                    return false;
                }
            } else {
                if (objB == h70.f.f34703j) {
                    return false;
                }
                if (objB == null) {
                    if (segment.v(index, objB, h70.f.f34698e)) {
                        return true;
                    }
                } else {
                    if (objB == h70.f.f34697d || objB == h70.f.f34701h || objB == h70.f.f34702i || objB == h70.f.f34704k || objB == h70.f.z()) {
                        return true;
                    }
                    if (objB != h70.f.f34699f) {
                        throw new IllegalStateException(("Unexpected cell state: " + objB).toString());
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater o0() {
        return f34667d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object o1(m<E> segment, int index, long r11, Object waiter) {
        Object objB = segment.B(index);
        if (objB == null) {
            if (r11 >= (f34667d.get(this) & 1152921504606846975L)) {
                if (waiter == null) {
                    return h70.f.f34707n;
                }
                if (segment.v(index, objB, waiter)) {
                    X();
                    return h70.f.f34706m;
                }
            }
        } else if (objB == h70.f.f34697d && segment.v(index, objB, h70.f.f34702i)) {
            X();
            return segment.D(index);
        }
        return p1(segment, index, r11, waiter);
    }

    private final Object p1(m<E> segment, int index, long r11, Object waiter) {
        while (true) {
            Object objB = segment.B(index);
            if (objB == null || objB == h70.f.f34698e) {
                if (r11 < (f34667d.get(this) & 1152921504606846975L)) {
                    if (segment.v(index, objB, h70.f.f34701h)) {
                        X();
                        return h70.f.f34708o;
                    }
                } else {
                    if (waiter == null) {
                        return h70.f.f34707n;
                    }
                    if (segment.v(index, objB, waiter)) {
                        X();
                        return h70.f.f34706m;
                    }
                }
            } else {
                if (objB != h70.f.f34697d) {
                    if (objB != h70.f.f34703j && objB != h70.f.f34701h) {
                        if (objB == h70.f.z()) {
                            X();
                            return h70.f.f34708o;
                        }
                        if (objB != h70.f.f34700g && segment.v(index, objB, h70.f.f34699f)) {
                            boolean z11 = objB instanceof WaiterEB;
                            if (z11) {
                                objB = ((WaiterEB) objB).waiter;
                            }
                            if (k1(objB, segment, index)) {
                                segment.F(index, h70.f.f34702i);
                                X();
                                return segment.D(index);
                            }
                            segment.F(index, h70.f.f34703j);
                            segment.C(index, false);
                            if (z11) {
                                X();
                            }
                            return h70.f.f34708o;
                        }
                    }
                    return h70.f.f34708o;
                }
                if (segment.v(index, objB, h70.f.f34702i)) {
                    X();
                    return segment.D(index);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int q1(m<E> segment, int index, E element, long s11, Object waiter, boolean closed) {
        segment.G(index, element);
        if (closed) {
            return r1(segment, index, element, s11, waiter, closed);
        }
        Object objB = segment.B(index);
        if (objB == null) {
            if (O(s11)) {
                if (segment.v(index, null, h70.f.f34697d)) {
                    return 1;
                }
            } else {
                if (waiter == null) {
                    return 3;
                }
                if (segment.v(index, null, waiter)) {
                    return 2;
                }
            }
        } else if (objB instanceof g3) {
            segment.w(index);
            if (j1(objB, element)) {
                segment.F(index, h70.f.f34702i);
                Q0();
                return 0;
            }
            if (segment.x(index, h70.f.f34704k) == h70.f.f34704k) {
                return 5;
            }
            segment.C(index, true);
            return 5;
        }
        return r1(segment, index, element, s11, waiter, closed);
    }

    private final int r1(m<E> segment, int index, E element, long s11, Object waiter, boolean closed) {
        while (true) {
            Object objB = segment.B(index);
            if (objB == null) {
                if (!O(s11) || closed) {
                    if (closed) {
                        if (segment.v(index, null, h70.f.f34703j)) {
                            segment.C(index, false);
                            return 4;
                        }
                    } else {
                        if (waiter == null) {
                            return 3;
                        }
                        if (segment.v(index, null, waiter)) {
                            return 2;
                        }
                    }
                } else if (segment.v(index, null, h70.f.f34697d)) {
                    return 1;
                }
            } else {
                if (objB != h70.f.f34698e) {
                    if (objB == h70.f.f34704k) {
                        segment.w(index);
                        return 5;
                    }
                    if (objB == h70.f.f34701h) {
                        segment.w(index);
                        return 5;
                    }
                    if (objB == h70.f.z()) {
                        segment.w(index);
                        V();
                        return 4;
                    }
                    segment.w(index);
                    if (objB instanceof WaiterEB) {
                        objB = ((WaiterEB) objB).waiter;
                    }
                    if (j1(objB, element)) {
                        segment.F(index, h70.f.f34702i);
                        Q0();
                        return 0;
                    }
                    if (segment.x(index, h70.f.f34704k) != h70.f.f34704k) {
                        segment.C(index, true);
                    }
                    return 5;
                }
                if (segment.v(index, objB, h70.f.f34697d)) {
                    return 1;
                }
            }
        }
    }

    private final void s0(long nAttempts) {
        if ((f34670g.addAndGet(this, nAttempts) & 4611686018427387904L) != 0) {
            while ((f34670g.get(this) & 4611686018427387904L) != 0) {
            }
        }
    }

    private final void s1(long value) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f34668e;
        while (true) {
            long j11 = atomicLongFieldUpdater.get(this);
            if (j11 >= value) {
                return;
            }
            long j12 = value;
            if (f34668e.compareAndSet(this, j11, j12)) {
                return;
            } else {
                value = j12;
            }
        }
    }

    static /* synthetic */ void t0(e eVar, long j11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((i11 & 1) != 0) {
            j11 = 1;
        }
        eVar.s0(j11);
    }

    private final void t1(long value) {
        long j11;
        long j12;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f34667d;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            j12 = 1152921504606846975L & j11;
            if (j12 >= value) {
                return;
            }
        } while (!f34667d.compareAndSet(this, j11, h70.f.w(j12, (int) (j11 >> 60))));
    }

    private final void u0() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f34675l;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, obj, obj == null ? h70.f.f34710q : h70.f.f34711r));
        if (obj == null) {
            return;
        }
        ((z30.l) obj).invoke(f0());
    }

    private final boolean v0(m<E> segment, int index, long globalIndex) {
        Object objB;
        do {
            objB = segment.B(index);
            if (objB != null && objB != h70.f.f34698e) {
                if (objB == h70.f.f34697d) {
                    return true;
                }
                if (objB == h70.f.f34703j || objB == h70.f.z() || objB == h70.f.f34702i || objB == h70.f.f34701h) {
                    return false;
                }
                if (objB == h70.f.f34700g) {
                    return true;
                }
                return objB != h70.f.f34699f && globalIndex == l0();
            }
        } while (!segment.v(index, objB, h70.f.f34701h));
        X();
        return false;
    }

    private final boolean w0(long sendersAndCloseStatusCur, boolean isClosedForReceive) {
        int i11 = (int) (sendersAndCloseStatusCur >> 60);
        if (i11 == 0 || i11 == 1) {
            return false;
        }
        if (i11 == 2) {
            U(sendersAndCloseStatusCur & 1152921504606846975L);
            return (isClosedForReceive && r0()) ? false : true;
        }
        if (i11 == 3) {
            T(sendersAndCloseStatusCur & 1152921504606846975L);
            return true;
        }
        throw new IllegalStateException(("unexpected close status: " + i11).toString());
    }

    private final boolean y0(long j11) {
        return w0(j11, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean z0(long j11) {
        return w0(j11, false);
    }

    protected boolean A0() {
        return false;
    }

    public boolean P(Throwable cause) {
        if (cause == null) {
            cause = new CancellationException("Channel was cancelled");
        }
        return S(cause, true);
    }

    protected boolean S(Throwable cause, boolean cancel) {
        if (cancel) {
            E0();
        }
        boolean zA = androidx.concurrent.futures.b.a(f34674k, this, h70.f.f34712s, cause);
        if (cancel) {
            F0();
        } else {
            G0();
        }
        V();
        K0();
        if (zA) {
            u0();
        }
        return zA;
    }

    protected final void W(long globalCellIndex) {
        m<E> mVarZ;
        UndeliveredElementException undeliveredElementExceptionC;
        m<E> mVar = (m) f34672i.get(this);
        while (true) {
            long j11 = f34668e.get(this);
            if (globalCellIndex < Math.max(((long) this.capacity) + j11, c0())) {
                return;
            }
            if (f34668e.compareAndSet(this, j11, 1 + j11)) {
                int i11 = h70.f.f34695b;
                long j12 = j11 / ((long) i11);
                int i12 = (int) (j11 % ((long) i11));
                if (mVar.id != j12) {
                    mVarZ = Z(j12, mVar);
                    if (mVarZ == null) {
                        continue;
                    }
                } else {
                    mVarZ = mVar;
                }
                Object objO1 = o1(mVarZ, i12, j11, null);
                if (objO1 != h70.f.f34708o) {
                    mVarZ.b();
                    z30.l<E, j0> lVar = this.onUndeliveredElement;
                    if (lVar != null && (undeliveredElementExceptionC = k70.x.c(lVar, objO1, null, 2, null)) != null) {
                        throw undeliveredElementExceptionC;
                    }
                } else if (j11 < p0()) {
                    mVarZ.b();
                }
                mVar = mVarZ;
            }
        }
    }

    @Override // h70.x
    public Object a(E element) {
        E e11;
        int i11;
        m mVar;
        e<E> eVar;
        if (i1(f34667d.get(this))) {
            return k.INSTANCE.b();
        }
        Object obj = h70.f.f34703j;
        m mVar2 = (m) n0().get(this);
        while (true) {
            long andIncrement = o0().getAndIncrement(this);
            long j11 = andIncrement & 1152921504606846975L;
            boolean zZ0 = z0(andIncrement);
            int i12 = h70.f.f34695b;
            long j12 = j11 / ((long) i12);
            int i13 = (int) (j11 % ((long) i12));
            if (mVar2.id != j12) {
                m mVarA0 = a0(j12, mVar2);
                if (mVarA0 != null) {
                    i11 = i13;
                    mVar = mVarA0;
                    eVar = this;
                    e11 = element;
                } else if (zZ0) {
                    return k.INSTANCE.a(m0());
                }
            } else {
                e11 = element;
                i11 = i13;
                mVar = mVar2;
                eVar = this;
            }
            int iQ1 = eVar.q1(mVar, i11, e11, j11, obj, zZ0);
            mVar2 = mVar;
            if (iQ1 == 0) {
                mVar2.b();
                return k.INSTANCE.c(j0.f45804a);
            }
            if (iQ1 == 1) {
                return k.INSTANCE.c(j0.f45804a);
            }
            if (iQ1 == 2) {
                if (zZ0) {
                    mVar2.t();
                    return k.INSTANCE.a(m0());
                }
                g3 g3Var = obj instanceof g3 ? (g3) obj : null;
                if (g3Var != null) {
                    V0(g3Var, mVar2, i11);
                }
                mVar2.t();
                return k.INSTANCE.b();
            }
            if (iQ1 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iQ1 == 4) {
                if (j11 < l0()) {
                    mVar2.b();
                }
                return k.INSTANCE.a(m0());
            }
            if (iQ1 == 5) {
                mVar2.b();
            }
            element = e11;
        }
    }

    @Override // h70.w
    public n70.g<k<E>> b() {
        C0484e c0484e = C0484e.f34682b;
        kotlin.jvm.internal.s.g(c0484e, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        z30.q qVar = (z30.q) u0.f(c0484e, 3);
        f fVar = f.f34683b;
        kotlin.jvm.internal.s.g(fVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new n70.h(this, qVar, (z30.q) u0.f(fVar, 3), this.onUndeliveredElementReceiveCancellationConstructor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h70.w
    public Object c() {
        m mVarZ;
        long j11 = f34668e.get(this);
        long j12 = f34667d.get(this);
        if (y0(j12)) {
            return k.INSTANCE.a(f0());
        }
        if (j11 >= (j12 & 1152921504606846975L)) {
            return k.INSTANCE.b();
        }
        Object obj = h70.f.f34704k;
        m mVar = (m) j0().get(this);
        while (!x0()) {
            long andIncrement = k0().getAndIncrement(this);
            int i11 = h70.f.f34695b;
            long j13 = andIncrement / ((long) i11);
            int i12 = (int) (andIncrement % ((long) i11));
            if (mVar.id != j13) {
                mVarZ = Z(j13, mVar);
                if (mVarZ == null) {
                    continue;
                }
            } else {
                mVarZ = mVar;
            }
            Object objO1 = o1(mVarZ, i12, andIncrement, obj);
            if (objO1 == h70.f.f34706m) {
                g3 g3Var = obj instanceof g3 ? (g3) obj : null;
                if (g3Var != null) {
                    U0(g3Var, mVarZ, i12);
                }
                u1(andIncrement);
                mVarZ.t();
                return k.INSTANCE.b();
            }
            if (objO1 != h70.f.f34708o) {
                if (objO1 == h70.f.f34707n) {
                    throw new IllegalStateException("unexpected");
                }
                mVarZ.b();
                return k.INSTANCE.c(objO1);
            }
            if (andIncrement < p0()) {
                mVarZ.b();
            }
            mVar = mVarZ;
        }
        return k.INSTANCE.a(f0());
    }

    @Override // h70.w
    public Object d(Continuation<? super k<? extends E>> continuation) {
        return Y0(this, continuation);
    }

    protected final Throwable f0() {
        return (Throwable) f34674k.get(this);
    }

    @Override // h70.w
    public Object h(Continuation<? super E> continuation) {
        return X0(this, continuation);
    }

    @Override // h70.x
    public boolean i(Throwable cause) {
        return S(cause, false);
    }

    @Override // h70.w
    public i<E> iterator() {
        return new a();
    }

    @Override // h70.x
    public Object j(E e11, Continuation<? super j0> continuation) {
        return g1(this, e11, continuation);
    }

    @Override // h70.w
    public final void k(CancellationException cause) {
        P(cause);
    }

    @Override // h70.x
    public void l(z30.l<? super Throwable, j0> handler) {
        if (androidx.concurrent.futures.b.a(f34675l, this, null, handler)) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f34675l;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != h70.f.f34710q) {
                if (obj == h70.f.f34711r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
        } while (!androidx.concurrent.futures.b.a(f34675l, this, h70.f.f34710q, h70.f.f34711r));
        handler.invoke(f0());
    }

    public final long l0() {
        return f34668e.get(this);
    }

    protected final Object l1(E element) {
        m mVarA0;
        int i11;
        e<E> eVar;
        Object obj = h70.f.f34697d;
        m mVar = (m) n0().get(this);
        while (true) {
            long andIncrement = o0().getAndIncrement(this);
            long j11 = andIncrement & 1152921504606846975L;
            boolean zZ0 = z0(andIncrement);
            int i12 = h70.f.f34695b;
            long j12 = j11 / ((long) i12);
            int i13 = (int) (j11 % ((long) i12));
            if (mVar.id != j12) {
                mVarA0 = a0(j12, mVar);
                if (mVarA0 != null) {
                    eVar = this;
                    i11 = i13;
                } else if (zZ0) {
                    return k.INSTANCE.a(m0());
                }
            } else {
                mVarA0 = mVar;
                i11 = i13;
                eVar = this;
            }
            E e11 = element;
            int iQ1 = eVar.q1(mVarA0, i11, e11, j11, obj, zZ0);
            mVar = mVarA0;
            if (iQ1 == 0) {
                mVar.b();
                return k.INSTANCE.c(j0.f45804a);
            }
            if (iQ1 == 1) {
                return k.INSTANCE.c(j0.f45804a);
            }
            if (iQ1 == 2) {
                if (zZ0) {
                    mVar.t();
                    return k.INSTANCE.a(m0());
                }
                g3 g3Var = obj instanceof g3 ? (g3) obj : null;
                if (g3Var != null) {
                    V0(g3Var, mVar, i11);
                }
                W((mVar.id * ((long) i12)) + ((long) i11));
                return k.INSTANCE.c(j0.f45804a);
            }
            if (iQ1 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iQ1 == 4) {
                if (j11 < l0()) {
                    mVar.b();
                }
                return k.INSTANCE.a(m0());
            }
            if (iQ1 == 5) {
                mVar.b();
            }
            element = e11;
        }
    }

    @Override // h70.x
    public boolean m() {
        return z0(f34667d.get(this));
    }

    protected final Throwable m0() {
        Throwable thF0 = f0();
        return thF0 == null ? new ClosedSendChannelException("Channel was closed") : thF0;
    }

    public final long p0() {
        return f34667d.get(this) & 1152921504606846975L;
    }

    public final boolean r0() {
        while (true) {
            m<E> mVarZ = (m) f34672i.get(this);
            long jL0 = l0();
            if (p0() <= jL0) {
                return false;
            }
            int i11 = h70.f.f34695b;
            long j11 = jL0 / ((long) i11);
            if (mVarZ.id == j11 || (mVarZ = Z(j11, mVarZ)) != null) {
                mVarZ.b();
                if (v0(mVarZ, (int) (jL0 % ((long) i11)), jL0)) {
                    return true;
                }
                f34668e.compareAndSet(this, jL0, 1 + jL0);
            } else if (((m) f34672i.get(this)).id < j11) {
                return false;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01dd, code lost:
    
        r16 = r7;
        r3 = (h70.m) r3.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01e6, code lost:
    
        if (r3 != null) goto L95;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instruction units count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h70.e.toString():java.lang.String");
    }

    public final void u1(long globalIndex) {
        e<E> eVar = this;
        if (eVar.B0()) {
            return;
        }
        while (eVar.c0() <= globalIndex) {
            eVar = this;
        }
        int i11 = h70.f.f34696c;
        for (int i12 = 0; i12 < i11; i12++) {
            long jC0 = eVar.c0();
            if (jC0 == (4611686018427387903L & f34670g.get(eVar)) && jC0 == eVar.c0()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f34670g;
        while (true) {
            long j11 = atomicLongFieldUpdater.get(eVar);
            if (atomicLongFieldUpdater.compareAndSet(eVar, j11, h70.f.v(j11 & 4611686018427387903L, true))) {
                break;
            } else {
                eVar = this;
            }
        }
        while (true) {
            long jC02 = eVar.c0();
            long j12 = f34670g.get(eVar);
            long j13 = j12 & 4611686018427387903L;
            boolean z11 = (4611686018427387904L & j12) != 0;
            if (jC02 == j13 && jC02 == eVar.c0()) {
                break;
            }
            if (z11) {
                eVar = this;
            } else {
                eVar = this;
                f34670g.compareAndSet(eVar, j12, h70.f.v(j13, true));
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f34670g;
        while (true) {
            long j14 = atomicLongFieldUpdater2.get(eVar);
            boolean zCompareAndSet = atomicLongFieldUpdater2.compareAndSet(eVar, j14, h70.f.v(j14 & 4611686018427387903L, false));
            AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
            if (zCompareAndSet) {
                return;
            }
            atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
            eVar = this;
        }
    }

    public boolean x0() {
        return y0(f34667d.get(this));
    }

    protected void K0() {
    }

    protected void Q0() {
    }

    protected void R0() {
    }
}
