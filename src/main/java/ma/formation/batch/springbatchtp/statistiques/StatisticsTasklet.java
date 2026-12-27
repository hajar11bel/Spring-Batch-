package ma.formation.batch.springbatchtp.statistiques;

import ma.formation.batch.springbatchtp.dao.ClientRepository;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.StepContribution;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.infrastructure.repeat.RepeatStatus;
import org.springframework.stereotype.Component;

@Component
public class StatisticsTasklet implements Tasklet {

    private final ClientRepository repository;

    public StatisticsTasklet(ClientRepository repository) {
        this.repository = repository;
    }

    @Override
    public RepeatStatus execute(
            StepContribution contribution,
            ChunkContext chunkContext) {

        long totalClients = repository.count();

        chunkContext.getStepContext()
                .getStepExecution()
                .getJobExecution()
                .getExecutionContext()
                .put("totalClients", totalClients);

        System.out.println("Nombre total clients : " + totalClients);

        return RepeatStatus.FINISHED;
    }
}
