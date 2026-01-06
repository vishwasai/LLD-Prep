package Service;

import domain.Atm;
import repository.ATMRepo;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

public class AtmService {
    private ATMRepo atmRepo;
    public AtmService(ATMRepo atmRepo) {
        this.atmRepo = atmRepo;
    }

    Map<String, ReentrantLock> lockMap = new ConcurrentHashMap<>();

    private ReentrantLock lock(String atmId) {
        ReentrantLock lock = lockMap.computeIfAbsent(atmId, k -> new ReentrantLock());
        lock.lock();
        try{
            return lockMap.get(atmId);
        }
        finally {
            lockMap.get(atmId).unlock();
        }
    }

    //    @Service
//    public class AtmService {
//
//        @Autowired
//        private AtmCashRepository atmCashRepository;
//
//        @Transactional
//        public AtmCash lockCash(String atmId) {
//            return atmCashRepository.findByAtmIdForUpdate(atmId)
//                    .orElseThrow(() -> new AtmNotFoundException());
//        }
//    }
//    @Repository
//    public interface AtmCashRepository extends JpaRepository<AtmCash, String> {
//
//        @Lock(LockModeType.PESSIMISTIC_WRITE)
//        @Query("SELECT a FROM AtmCash a WHERE a.atmId = :atmId")
//        Optional<AtmCash> findByAtmIdForUpdate(@Param("atmId") String atmId);
//    }


    public Atm getAtmById(String id) {
        if(id==null) {
            throw new IllegalArgumentException("Invlaid Id");
        }
        return atmRepo.getAtm(id);
    }

}
