package org.itstep.mystat.java_8.model.data;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.itstep.mystat.java_8.my_interface.Converted;

public class InitialContent {

	private List<Partition> partitions = new ArrayList<>();

	public InitialContent(int numberPartitions, int numberTopicsInPartition, int numberQuestionsInTopic) {
		List<Topic> topics = new ArrayList<>();
		Map<String, Question> questions = new LinkedHashMap<>();
		String number;
		Converted<List<Integer>, String> converter = Converted::convertIntegersToString;
		for (int i = 1; i <= numberPartitions; i++) {
			for (int j = 1; j <= numberTopicsInPartition; j++) {
				for (int k = 1; k <= numberQuestionsInTopic; k++) {
					number = converter.convert(Arrays.asList(i, j, k));
					questions.put(number, new Question(number, "Вопрос №" + number, "Ответ к вопросу №" + number));
				}
				number = converter.convert(Arrays.asList(i, j));
				topics.add(new Topic(number, "Тема №" + number, questions));
				questions = new LinkedHashMap<>();
			}
			number = converter.convert(Arrays.asList(i));
			partitions.add(new Partition(number, "Раздел №" + number, topics));
			topics = new ArrayList<>();
		}
	}

	public List<Partition> getPartitions() {
		return partitions;
	}

	public void setPartitions(List<Partition> partitions) {
		this.partitions = partitions;
	}

}
