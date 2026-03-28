package code.design.pattern;

public class BulkHead {
  /*
   * The Bulkhead pattern is a resilience pattern used to isolate different parts of a system 
   * so that failure in one part doesn’t bring down the whole system
   */
	
	// One slow/failing service consumes all threads/resources
	// Entire system becomes unavailable
	
	// Each service gets its own resource pool
	// 1. Thread Pool Bulkhead
	       // - Separate thread pools for different services
	// 2. Semaphore Bulkhead
	       // Limit number of concurrent calls
}
