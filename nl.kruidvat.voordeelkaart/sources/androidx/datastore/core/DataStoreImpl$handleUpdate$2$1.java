package androidx.datastore.core;

import androidx.datastore.core.Message;
import f70.o0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import l30.j0;
import l30.v;
import z30.p;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: DataStoreImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataStoreImpl$handleUpdate$2$1", f = "DataStoreImpl.kt", l = {256, 262, 265}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lf70/o0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
final class DataStoreImpl$handleUpdate$2$1<T> extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super T>, Object> {
    final /* synthetic */ DataStoreImpl<T> $this_runCatching;
    final /* synthetic */ Message.Update<T> $update;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DataStoreImpl$handleUpdate$2$1(DataStoreImpl<T> dataStoreImpl, Message.Update<T> update, Continuation<? super DataStoreImpl$handleUpdate$2$1> continuation) {
        super(2, continuation);
        this.$this_runCatching = dataStoreImpl;
        this.$update = update;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
        return new DataStoreImpl$handleUpdate$2$1(this.$this_runCatching, this.$update, continuation);
    }

    @Override // z30.p
    public final Object invoke(o0 o0Var, Continuation<? super T> continuation) {
        return ((DataStoreImpl$handleUpdate$2$1) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objF = q30.b.f();
        int i11 = this.label;
        if (i11 == 0) {
            v.b(obj);
            State<T> currentState = ((DataStoreImpl) this.$this_runCatching).inMemoryCache.getCurrentState();
            if (currentState instanceof Data) {
                DataStoreImpl<T> dataStoreImpl = this.$this_runCatching;
                p<T, Continuation<? super T>, Object> transform = this.$update.getTransform();
                p30.h callerContext = this.$update.getCallerContext();
                this.label = 1;
                Object objTransformAndWrite = dataStoreImpl.transformAndWrite(transform, callerContext, this);
                if (objTransformAndWrite != objF) {
                    return objTransformAndWrite;
                }
            } else {
                if (!(currentState instanceof ReadException) && !(currentState instanceof UnInitialized)) {
                    if (currentState instanceof Final) {
                        throw ((Final) currentState).getFinalException();
                    }
                    if (currentState instanceof NoValueDataState) {
                        throw new IllegalStateException(DataStoreImpl.BUG_MESSAGE);
                    }
                    throw new NoWhenBranchMatchedException();
                }
                if (currentState != this.$update.getLastState()) {
                    throw ((ReadException) currentState).getReadException();
                }
                DataStoreImpl<T> dataStoreImpl2 = this.$this_runCatching;
                this.label = 2;
                if (dataStoreImpl2.readAndInitOrPropagateAndThrowFailure(this) != objF) {
                }
            }
        }
        if (i11 == 1) {
            v.b(obj);
            return obj;
        }
        if (i11 != 2) {
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            return obj;
        }
        v.b(obj);
        DataStoreImpl<T> dataStoreImpl3 = this.$this_runCatching;
        p<T, Continuation<? super T>, Object> transform2 = this.$update.getTransform();
        p30.h callerContext2 = this.$update.getCallerContext();
        this.label = 3;
        Object objTransformAndWrite2 = dataStoreImpl3.transformAndWrite(transform2, callerContext2, this);
        return objTransformAndWrite2 == objF ? objF : objTransformAndWrite2;
    }
}
