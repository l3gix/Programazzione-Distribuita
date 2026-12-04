/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package beershop;

import java.util.concurrent.atomic.AtomicInteger;
import javax.interceptor.AroundInvoke;
import javax.interceptor.Interceptor;
import javax.interceptor.InvocationContext;

/**
 *
 * @author l3gix
 */
@Interceptor
@CountInvocations
public class CounterInterceptor {
    private static final AtomicInteger counter = new AtomicInteger(0);

    @AroundInvoke
    public Object count(InvocationContext ctx) throws Exception {

        System.out.println("Numero di invocazioni: "
                + counter.incrementAndGet());

        return ctx.proceed();
    }
}
